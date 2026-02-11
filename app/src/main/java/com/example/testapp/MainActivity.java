package com.example.testapp;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.testapp.databinding.ActivityMainBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ArrayList<EventInfo> eventHistory = new ArrayList<>();
    private EventAdapter adapter;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault());
    private long lastTouchMoveTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setTitle("Button Code Display");

        // Setup RecyclerView
        adapter = new EventAdapter(eventHistory);
        binding.eventHistoryRecycler.setLayoutManager(new LinearLayoutManager(this));
        binding.eventHistoryRecycler.setAdapter(adapter);

        // Setup FAB to clear history
        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                eventHistory.clear();
                adapter.notifyDataSetChanged();
                binding.latestEventCard.setVisibility(View.GONE);
            }
        });

        // Initially hide the latest event card
        binding.latestEventCard.setVisibility(View.GONE);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        logKeyEvent(event);
        return super.dispatchKeyEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        logTouchEvent(event);
        return super.dispatchTouchEvent(event);
    }

    private void logKeyEvent(KeyEvent event) {
        int keyCode = event.getKeyCode();
        String keyName = getKeyName(keyCode);
        String eventType = getEventType(keyCode);
        String action = getActionString(event.getAction());

        EventInfo eventInfo = new EventInfo(
                eventType,
                keyCode,
                keyName,
                action,
                System.currentTimeMillis(),
                ""
        );

        addEventToHistory(eventInfo);
    }

    private void logTouchEvent(MotionEvent event) {
        int action = event.getAction();
        String actionString = getTouchActionString(action);

        // Throttle MOVE events to avoid flooding
        if (action == MotionEvent.ACTION_MOVE) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastTouchMoveTime < 100) {
                return; // Skip this MOVE event
            }
            lastTouchMoveTime = currentTime;
        }

        String extraInfo = String.format(Locale.getDefault(),
                "X=%.1f, Y=%.1f", event.getX(), event.getY());

        EventInfo eventInfo = new EventInfo(
                "TOUCH",
                action,
                actionString,
                actionString,
                System.currentTimeMillis(),
                extraInfo
        );

        addEventToHistory(eventInfo);
    }

    private void addEventToHistory(EventInfo event) {
        // Remove oldest item if we're at capacity
        if (eventHistory.size() >= 100) {
            eventHistory.remove(eventHistory.size() - 1);
            adapter.notifyItemRemoved(eventHistory.size());
        }

        // Add new item to front
        eventHistory.add(0, event);
        adapter.notifyItemInserted(0);
        binding.eventHistoryRecycler.smoothScrollToPosition(0);

        // Update latest event card
        updateLatestEventCard(event);
    }

    private void updateLatestEventCard(EventInfo event) {
        binding.latestEventCard.setVisibility(View.VISIBLE);

        // Set type badge
        binding.latestEventType.setText(event.eventType);
        int backgroundColor;
        if (event.eventType.equals("HARDWARE")) {
            backgroundColor = ContextCompat.getColor(this, R.color.event_hardware);
        } else if (event.eventType.equals("KEYBOARD")) {
            backgroundColor = ContextCompat.getColor(this, R.color.event_keyboard);
        } else {
            backgroundColor = ContextCompat.getColor(this, R.color.event_touch);
        }
        binding.latestEventType.setBackgroundColor(backgroundColor);

        // Set code and name
        binding.latestEventCodeName.setText("Code: " + event.code + " - " + event.name);

        // Set action
        binding.latestEventAction.setText("Action: " + event.action);

        // Set timestamp
        String formattedTime = timeFormat.format(new Date(event.timestamp));
        binding.latestEventTimestamp.setText(formattedTime);

        // Set extra info
        if (event.extraInfo != null && !event.extraInfo.isEmpty()) {
            binding.latestEventExtra.setVisibility(View.VISIBLE);
            binding.latestEventExtra.setText(event.extraInfo);
        } else {
            binding.latestEventExtra.setVisibility(View.GONE);
        }
    }

    private String getKeyName(int keyCode) {
        String name = KeyEvent.keyCodeToString(keyCode);
        // Strip "KEYCODE_" prefix for cleaner display
        return name.startsWith("KEYCODE_") ? name.substring(8) : name;
    }

    private String getEventType(int keyCode) {
        if (keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN ||
            keyCode == KeyEvent.KEYCODE_POWER || keyCode == KeyEvent.KEYCODE_BACK ||
            keyCode == KeyEvent.KEYCODE_HOME || keyCode == KeyEvent.KEYCODE_MENU ||
            keyCode == KeyEvent.KEYCODE_CAMERA) {
            return "HARDWARE";
        } else if ((keyCode >= KeyEvent.KEYCODE_0 && keyCode <= KeyEvent.KEYCODE_9) ||
                   (keyCode >= KeyEvent.KEYCODE_A && keyCode <= KeyEvent.KEYCODE_Z) ||
                   keyCode == KeyEvent.KEYCODE_SPACE || keyCode == KeyEvent.KEYCODE_ENTER ||
                   keyCode == KeyEvent.KEYCODE_DEL || keyCode == KeyEvent.KEYCODE_TAB) {
            return "KEYBOARD";
        }
        return "HARDWARE";  // Default for other keys
    }

    private String getActionString(int action) {
        switch (action) {
            case KeyEvent.ACTION_DOWN:
                return "DOWN";
            case KeyEvent.ACTION_UP:
                return "UP";
            case KeyEvent.ACTION_MULTIPLE:
                return "MULTIPLE";
            default:
                return "UNKNOWN";
        }
    }

    private String getTouchActionString(int action) {
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                return "ACTION_DOWN";
            case MotionEvent.ACTION_UP:
                return "ACTION_UP";
            case MotionEvent.ACTION_MOVE:
                return "ACTION_MOVE";
            case MotionEvent.ACTION_CANCEL:
                return "ACTION_CANCEL";
            default:
                return "ACTION_" + action;
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
