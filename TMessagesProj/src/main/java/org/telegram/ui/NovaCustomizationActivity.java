package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextSettingsCell;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.RecyclerListView;
import java.util.ArrayList;
import java.util.List;

/** NOVA customization hub built on Telegram's native theme and message-rendering systems. */
public class NovaCustomizationActivity extends BaseFragment {
    private RecyclerListView listView;
    private List<Row> rows = new ArrayList<>();
    private static final int TYPE_HEADER=0, TYPE_INFO=1, TYPE_THEME=2, TYPE_SETTING=3, TYPE_SLIDER=4;
    private static final Palette[] PALETTES = new Palette[]{
        new Palette("Nova Blue", 0xFF123B72, 0xFF2F80ED),
        new Palette("Nebula Violet", 0xFF35135F, 0xFF8B5CF6),
        new Palette("Electric Cyan", 0xFF073B4C, 0xFF06B6D4),
        new Palette("Solar Gold", 0xFF5C3A00, 0xFFF5B942),
        new Palette("Crimson Pulse", 0xFF5B1021, 0xFFF04462),
        new Palette("Emerald Glow", 0xFF123F2C, 0xFF31C48D),
        new Palette("Arctic Frost", 0xFF193047, 0xFFA8D8F0),
        new Palette("Midnight", 0xFF080D1C, 0xFF1D2945),
        new Palette("Ocean Deep", 0xFF082F49, 0xFF0284C7),
        new Palette("Aurora Green", 0xFF064E3B, 0xFF34D399),
        new Palette("Rose Quartz", 0xFF6B2147, 0xFFF9A8D4),
        new Palette("Sapphire", 0xFF172554, 0xFF60A5FA),
        new Palette("Amethyst", 0xFF3B0764, 0xFFC084FC),
        new Palette("Amber", 0xFF78350F, 0xFFFBBF24),
        new Palette("Ruby", 0xFF7F1D1D, 0xFFFB7185),
        new Palette("Jade", 0xFF064E3B, 0xFF6EE7B7),
        new Palette("Skyline", 0xFF0C4A6E, 0xFF38BDF8),
        new Palette("Galaxy", 0xFF312E81, 0xFFA78BFA),
        new Palette("Cosmic Dust", 0xFF272044, 0xFFE879F9),
        new Palette("Starlight", 0xFF172554, 0xFFE0E7FF),
        new Palette("Moonlight", 0xFF1E293B, 0xFFCBD5E1),
        new Palette("Deep Space", 0xFF020617, 0xFF334155),
        new Palette("Blue Flame", 0xFF1E3A8A, 0xFF38BDF8),
        new Palette("Iceberg", 0xFF164E63, 0xFFBAE6FD),
        new Palette("Cyberpunk", 0xFF3B0764, 0xFFF472B6),
        new Palette("Laser Pink", 0xFF831843, 0xFFF0ABFC),
        new Palette("Neon Lime", 0xFF365314, 0xFFA3E635),
        new Palette("Ultraviolet", 0xFF312E81, 0xFFC4B5FD),
        new Palette("Magenta Rush", 0xFF701A75, 0xFFF0ABFC),
        new Palette("Coral Reef", 0xFF164E63, 0xFF67E8F9),
        new Palette("Tropical", 0xFF134E4A, 0xFF2DD4BF),
        new Palette("Mint", 0xFF064E3B, 0xFFA7F3D0),
        new Palette("Forest", 0xFF14532D, 0xFF86EFAC),
        new Palette("Pine", 0xFF365314, 0xFFBEF264),
        new Palette("Lavender", 0xFF4C1D95, 0xFFDDD6FE),
        new Palette("Lilac", 0xFF581C87, 0xFFE9D5FF),
        new Palette("Orchid", 0xFF701A75, 0xFFF5D0FE),
        new Palette("Peach", 0xFF7C2D12, 0xFFFDBA74),
        new Palette("Sunset", 0xFF7F1D1D, 0xFFFDBA74),
        new Palette("Dusk", 0xFF312E81, 0xFFA5B4FC),
        new Palette("Dawn", 0xFF78350F, 0xFFFDE68A),
        new Palette("Sandstone", 0xFF44403C, 0xFFD6D3D1),
        new Palette("Copper", 0xFF7C2D12, 0xFFFDBA74),
        new Palette("Bronze", 0xFF713F12, 0xFFFDE68A),
        new Palette("Silver", 0xFF334155, 0xFFE2E8F0),
        new Palette("Platinum", 0xFF1E293B, 0xFFE2E8F0),
        new Palette("Graphite", 0xFF0F172A, 0xFF64748B),
        new Palette("Charcoal", 0xFF111827, 0xFF475569),
        new Palette("Obsidian", 0xFF111827, 0xFF374151),
        new Palette("Onyx", 0xFF18181B, 0xFFA1A1AA),
        new Palette("Cloud", 0xFF334155, 0xFFF8FAFC),
        new Palette("Pearl", 0xFF44403C, 0xFFFAE8FF),
        new Palette("Denim", 0xFF1E3A8A, 0xFF93C5FD),
        new Palette("Cobalt", 0xFF1D4ED8, 0xFF60A5FA),
        new Palette("Indigo", 0xFF312E81, 0xFF818CF8),
        new Palette("Teal", 0xFF134E4A, 0xFF5EEAD4),
        new Palette("Turquoise", 0xFF164E63, 0xFF22D3EE),
        new Palette("Aqua", 0xFF155E75, 0xFF67E8F9),
        new Palette("Lava", 0xFF450A0A, 0xFFFB7185),
        new Palette("Inferno", 0xFF7F1D1D, 0xFFF97316)
    };
    private static class Palette { final String name; final int start,end; Palette(String n,int s,int e){name=n;start=s;end=e;} }
    private static class Row { int type,id; String title,subtitle; Row(int t,int i,String a,String b){type=t;id=i;title=a;subtitle=b;} }
    public NovaCustomizationActivity(){ super(); }
    @Override public View createView(Context context) {
        actionBar = new ActionBar(context);
        actionBar.setTitle("NOVA Customization");
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick(){ @Override public void onItemClick(int id){ if(id==-1) finishFragment(); }});
        fragmentView = new LinearLayout(context);
        ((LinearLayout)fragmentView).setOrientation(LinearLayout.VERTICAL);
        listView = new RecyclerListView(context);
        listView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(context));
        rebuildRows();
        listView.setAdapter(new RecyclerListView.SelectionAdapter(){
            @Override public int getItemCount(){return rows.size();}
            @Override public int getItemViewType(int p){return rows.get(p).type;}
            @Override public boolean isEnabled(RecyclerView.ViewHolder h){int t=h.getItemViewType();return t==TYPE_THEME||t==TYPE_SETTING||t==TYPE_SLIDER;}
            @Override public RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup parent,int type){
                View v;
                if(type==TYPE_HEADER){ HeaderCell c=new HeaderCell(context); v=c; }
                else if(type==TYPE_INFO){ TextView c=new TextView(context); c.setTextSize(13); c.setPadding(AndroidUtilities.dp(16),AndroidUtilities.dp(10),AndroidUtilities.dp(16),AndroidUtilities.dp(10)); v=c; }
                else { TextSettingsCell c=new TextSettingsCell(context); v=c; }
                return new RecyclerView.ViewHolder(v){};
            }
            @Override public void onBindViewHolder(RecyclerView.ViewHolder h,int p){
                Row r=rows.get(p); View v=h.itemView;
                if(v instanceof HeaderCell){((HeaderCell)v).setText(r.title);}
                else if(v instanceof TextSettingsCell){
                    String value=r.subtitle;
                    if(r.id==1001)value=String.valueOf(SharedConfig.fontSize)+" sp";
                    if(r.id==1002)value=String.valueOf(SharedConfig.bubbleRadius)+" dp";
                    if(r.id==1003)value=SharedConfig.useSystemBoldFont?"On":"Off";
                            ((TextSettingsCell)v).setTextAndValue(r.title,value,true);
                } else if(v instanceof TextView){((TextView)v).setText(r.title+"\n"+r.subtitle);((TextView)v).setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));}
            }
        });
        listView.setOnItemClickListener((view,position)->onRowClick(position));
        ((LinearLayout)fragmentView).addView(listView,new LinearLayout.LayoutParams(-1,-1));
        return fragmentView;
    }
    private void rebuildRows(){
        rows.clear(); rows.add(new Row(TYPE_INFO,0,"Personalize NOVA","60 curated color and gradient palettes, message appearance and typography. Changes are stored on this device."));
        rows.add(new Row(TYPE_HEADER,0,"COLOR & GRADIENT PRESETS",null));
        for(int i=0;i<PALETTES.length;i++) rows.add(new Row(TYPE_THEME,2000+i,PALETTES[i].name,"Tap to apply")); 
        rows.add(new Row(TYPE_HEADER,0,"CHAT APPEARANCE",null));
        rows.add(new Row(TYPE_SETTING,1001,"Message font size",null));
        rows.add(new Row(TYPE_SETTING,1002,"Message bubble corners",null));
        rows.add(new Row(TYPE_SETTING,1003,"System bold font",null));
        rows.add(new Row(TYPE_INFO,0,"More NOVA controls","Use the native Theme Editor for per-element colors and wallpapers. Custom notification sounds and app-lock controls are not included until their dedicated implementations are added."));
        rows.add(new Row(TYPE_HEADER,0,"NATIVE TELEGRAM FEATURES",null));
        rows.add(new Row(TYPE_SETTING,1005,"Themes & app icons","Native theme editor and launcher icon selector"));
        rows.add(new Row(TYPE_SETTING,1007,"Notification sound settings","Native notification categories and sounds"));
        rows.add(new Row(TYPE_SETTING,1008,"Privacy & app lock settings","Native passcode and privacy controls"));
        rows.add(new Row(TYPE_SETTING,1009,"Chat folders & organization","Native chat folders and filters"));
    }
    private void onRowClick(int position){
        if(position<0||position>=rows.size())return; Row r=rows.get(position);
        if(r.id>=2000){ applyPalette(PALETTES[r.id-2000]); return; }
        switch(r.id){
            case 1001: showNumberPicker("Message font size", SharedConfig.fontSize, 12, 24, n -> {
                SharedConfig.fontSize = n; saveInt("fons_size", n); SharedConfig.fontSizeIsDefault = false;
                Theme.createCommonMessageResources();
                if (listView != null && listView.getAdapter() != null) listView.getAdapter().notifyDataSetChanged();
            }); break;
            case 1002: showNumberPicker("Message bubble corners", SharedConfig.bubbleRadius, 8, 28, n -> {
                SharedConfig.bubbleRadius = n; saveInt("bubbleRadius", n);
                if (listView != null && listView.getAdapter() != null) listView.getAdapter().notifyDataSetChanged();
            }); break;
            case 1003:
                SharedConfig.toggleUseSystemBoldFont();
                if (listView != null && listView.getAdapter() != null) listView.getAdapter().notifyDataSetChanged();
                break;
            case 1005: presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC));break;
            case 1006: presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC));break;
            case 1007: presentFragment(new NotificationsSettingsActivity());break;
            case 1008: presentFragment(new PrivacySettingsActivity());break;
            case 1009: presentFragment(new FiltersSetupActivity());break;
        }
    }
    private interface IntCallback { void done(int value); }
    private interface IntCallback { void done(int value); }
    private void showNumberPicker(String title, int current, int min, int max, IntCallback callback) {
        android.content.Context context = getParentActivity();
        if (context == null || isFinished) return;
        String[] values = new String[max - min + 1];
        for (int i = 0; i < values.length; i++) values[i] = String.valueOf(min + i);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        builder.setSingleChoiceItems(values, Math.max(0, Math.min(max - min, current - min)), (dialog, which) -> {
            callback.done(min + which);
            dialog.dismiss();
        });
        builder.setNegativeButton("Cancel", null);
        showDialog(builder.create());
    }
    private void saveInt(String key,int value){ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", android.app.Activity.MODE_PRIVATE).edit().putInt(key,value).apply();}
    private void applyPalette(Palette palette){
        if (getParentActivity() == null || isFinished) return;
        try {
        Theme.ThemeInfo info = Theme.getCurrentTheme();
        if (info == null) {
            Toast.makeText(getParentActivity(), "No active theme is available.", Toast.LENGTH_SHORT).show();
            return;
        }
        Theme.ThemeAccent accent = info.getAccent(true);
        if (accent == null) {
            Toast.makeText(getParentActivity(), "This theme does not support editable accent palettes.", Toast.LENGTH_SHORT).show();
            return;
        }
        accent.accentColor = palette.start;
        accent.accentColor2 = palette.end;
        accent.myMessagesAccentColor = palette.end;
        accent.myMessagesGradientAccentColor1 = palette.start;
        accent.myMessagesGradientAccentColor2 = palette.end;
        accent.myMessagesGradientAccentColor3 = 0;
        accent.myMessagesAnimated = false;
        accent.parentTheme = info;
        Theme.saveThemeAccents(info, true, false, false, false);
        Theme.switchThemeWithReveal(info, info == Theme.getCurrentNightTheme(), info.currentAccentId, null);
        Toast.makeText(getParentActivity(), "Applied " + palette.name, Toast.LENGTH_SHORT).show();
        } catch (Throwable error) {
            Toast.makeText(getParentActivity(), "Could not apply palette. Please try the native Theme Editor.", Toast.LENGTH_LONG).show();
        }
    }
}
