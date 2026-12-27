package com.pakistanjobs.youtubeaistudio;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private EditText topicInput, detailInput, keywordInput, channelInput;
    private Spinner languageSpinner, formatSpinner;
    private TextView selectedFile, resultTitle, resultDescription, resultTags, resultHashtags;
    private String pickedName = "No video selected";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildScreen();
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }

    private TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setTextColor(0xFF172B25);
        return t;
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(28));
        root.setBackgroundColor(0xFFF4F8F6);
        scroll.addView(root);

        TextView heading = text("Pakistan YouTube AI Studio", 24, true);
        heading.setTextColor(0xFF064E3B);
        root.addView(heading);
        TextView sub = text("Free, on-device YouTube SEO helper", 14, false);
        sub.setPadding(0, dp(4), 0, dp(16)); root.addView(sub);

        Button choose = new Button(this); choose.setText("Select video (optional)");
        root.addView(choose);
        selectedFile = text(pickedName, 12, false);
        selectedFile.setPadding(0, dp(5), 0, dp(12)); root.addView(selectedFile);
        choose.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.setType("video/*"); i.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(i, 44);
        });

        root.addView(label("Video topic / main subject *"));
        topicInput = edit("e.g. Attan dance, village life, cooking recipe"); root.addView(topicInput);
        root.addView(label("What happens in the video? (recommended)"));
        detailInput = edit("Briefly describe the actual video so the SEO matches it."); root.addView(detailInput);
        root.addView(label("Keywords (comma separated, optional)"));
        keywordInput = edit("e.g. Pashto dance, traditional dance, culture"); root.addView(keywordInput);
        root.addView(label("Channel name (optional)"));
        channelInput = edit("Your channel name"); root.addView(channelInput);

        root.addView(label("Output language"));
        languageSpinner = spinner(new String[]{"English", "Urdu (Roman Urdu)", "Urdu"});
        root.addView(languageSpinner);
        root.addView(label("Video format"));
        formatSpinner = spinner(new String[]{"YouTube Shorts", "Regular YouTube video"});
        root.addView(formatSpinner);

        Button generate = new Button(this);
        generate.setText("GENERATE YOUTUBE SEO");
        generate.setTextColor(0xFFFFFFFF);
        generate.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF087F5B));
        root.addView(generate);
        generate.setOnClickListener(v -> generateSeo());

        root.addView(section("Your SEO package"));
        resultTitle = output(root, "TITLE");
        resultDescription = output(root, "DESCRIPTION");
        resultTags = output(root, "TAGS");
        resultHashtags = output(root, "HASHTAGS");

        TextView note = text("Privacy: this basic version does not upload your video. It uses the topic and details you enter to create SEO suggestions. Always check that every title, tag and claim accurately describes your video.", 12, false);
        note.setTextColor(0xFF52645D); note.setPadding(0, dp(18), 0, 0); root.addView(note);

        setContentView(scroll);
    }

    private TextView label(String s) {
        TextView t = text(s, 14, true); t.setPadding(0, dp(12), 0, dp(5)); return t;
    }
    private EditText edit(String hint) {
        EditText e = new EditText(this); e.setSingleLine(false); e.setMinLines(1);
        e.setTextSize(15); e.setHint(hint); e.setPadding(dp(12), dp(8), dp(12), dp(8));
        e.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF9AAFA5));
        return e;
    }
    private Spinner spinner(String[] items) {
        Spinner s = new Spinner(this);
        ArrayAdapter<String> a = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        s.setAdapter(a); return s;
    }
    private TextView section(String s) {
        TextView t = text(s, 20, true); t.setTextColor(0xFF064E3B);
        t.setPadding(0, dp(22), 0, dp(8)); return t;
    }
    private TextView output(LinearLayout root, String heading) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(12), dp(10), dp(12), dp(10));
        card.setBackgroundColor(0xFFFFFFFF);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.setMargins(0, dp(6), 0, dp(6)); root.addView(card, cp);
        TextView h = text(heading, 12, true); h.setTextColor(0xFF087F5B); card.addView(h);
        TextView body = text("Your result will appear here.", 14, false);
        body.setPadding(0, dp(6), 0, dp(8)); card.addView(body);
        Button copy = new Button(this); copy.setText("Copy " + heading);
        copy.setOnClickListener(v -> {
            ClipboardManager cm = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText(heading, body.getText()));
            Toast.makeText(this, heading + " copied", Toast.LENGTH_SHORT).show();
        });
        card.addView(copy);
        return body;
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 44 && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                pickedName = uri.getLastPathSegment() == null ? "Video selected" : uri.getLastPathSegment();
                selectedFile.setText("Selected: " + pickedName);
            }
        }
    }

    private void generateSeo() {
        String topic = topicInput.getText().toString().trim();
        if (topic.isEmpty()) { topicInput.setError("Please enter the video topic"); topicInput.requestFocus(); return; }
        String details = detailInput.getText().toString().trim();
        String channel = channelInput.getText().toString().trim();
        String lang = languageSpinner.getSelectedItem().toString();
        boolean shorts = formatSpinner.getSelectedItemPosition() == 0;
        String keyText = keywordInput.getText().toString().trim();
        ArrayList<String> keys = new ArrayList<>();
        keys.add(topic);
        if (!keyText.isEmpty()) for (String k : keyText.split(",")) if (!k.trim().isEmpty()) keys.add(k.trim());
        keys = unique(keys, 12);

        String title;
        String description;
        if (lang.startsWith("Urdu")) {
            title = shorts ? topic + " | Zabardast Short Video #Shorts" : topic + " | Mukammal Video";
            description = "Is video mein " + topic + " ke bare mein dekhein.";
            if (!details.isEmpty()) description += "\n\nVideo ki tafseel: " + details;
            description += "\n\nAgar video pasand aaye to Like, Share aur Subscribe karein!";
            if (!channel.isEmpty()) description += "\n\nChannel: " + channel;
            description += "\n\nSearch keywords: " + join(keys);
        } else {
            title = shorts ? topic + " | Must Watch #Shorts" : topic + " | Full Video";
            description = "Watch this video about " + topic + ".";
            if (!details.isEmpty()) description += "\n\nIn this video: " + details;
            description += "\n\nIf you enjoyed the video, please like, share and subscribe!";
            if (!channel.isEmpty()) description += "\n\nChannel: " + channel;
            description += "\n\nTopics covered: " + join(keys);
        }
        StringBuilder tags = new StringBuilder();
        for (String k : keys) { if (tags.length() > 0) tags.append(", "); tags.append(k); }
        tags.append(", youtube, ").append(shorts ? "shorts" : "video");
        StringBuilder hashtags = new StringBuilder();
        for (String k : keys) {
            String h = k.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N} ]", "").trim().replaceAll("\\s+", "");
            if (!h.isEmpty() && hashtags.length() < 100) hashtags.append("#").append(h).append(" ");
        }
        hashtags.append(shorts ? "#Shorts" : "#YouTube");
        resultTitle.setText(title);
        resultDescription.setText(description);
        resultTags.setText(tags.toString());
        resultHashtags.setText(hashtags.toString().trim());
        Toast.makeText(this, "SEO package generated. Review before publishing.", Toast.LENGTH_LONG).show();
    }

    private ArrayList<String> unique(ArrayList<String> input, int max) {
        LinkedHashMap<String,String> map = new LinkedHashMap<>();
        for (String s : input) map.put(s.toLowerCase(Locale.ROOT), s);
        ArrayList<String> out = new ArrayList<>(map.values());
        if (out.size() > max) return new ArrayList<>(out.subList(0, max));
        return out;
    }
    private String join(ArrayList<String> a) {
        StringBuilder b = new StringBuilder();
        for (String s : a) { if (b.length() > 0) b.append(", "); b.append(s); }
        return b.toString();
    }
}
