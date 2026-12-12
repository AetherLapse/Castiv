package com.vinayak.toshibacast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u001e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020!H\u0002J\b\u0010$\u001a\u00020!H\u0002J\u0012\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020!H\u0014J\b\u0010)\u001a\u00020!H\u0014J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u000bH\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020!H\u0002J\b\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020!H\u0002J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\u0018H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0015\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0018 \u0019*\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u00062"}, d2 = {"Lcom/vinayak/toshibacast/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "currentItem", "Lcom/vinayak/toshibacast/MediaItem;", "currentKind", "Lcom/vinayak/toshibacast/MediaKind;", "deviceAdapter", "Lcom/vinayak/toshibacast/DeviceAdapter;", "devices", "", "Lcom/vinayak/toshibacast/DlnaDevice;", "dlna", "Lcom/vinayak/toshibacast/DlnaClient;", "mediaAdapter", "Lcom/vinayak/toshibacast/MediaAdapter;", "mediaList", "", "newestFirst", "", "overlayPromptShown", "permLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "kotlin.jvm.PlatformType", "searchTerm", "selectedDevice", "servicePlaying", "stateReceiver", "com/vinayak/toshibacast/MainActivity$stateReceiver$1", "Lcom/vinayak/toshibacast/MainActivity$stateReceiver$1;", "castItem", "", "item", "installCrashLogger", "loadMedia", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "pickDevice", "dev", "promptOverlayPermission", "requestPermissionsAndLoad", "scan", "showLog", "showNowPlaying", CastService.EXTRA_TITLE, "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class MainActivity extends AppCompatActivity {
    private MediaItem currentItem;
    private DlnaClient dlna;
    private boolean overlayPromptShown;
    private final ActivityResultLauncher<String[]> permLauncher;
    private DlnaDevice selectedDevice;
    private boolean servicePlaying;
    private final MainActivity$stateReceiver$1 stateReceiver;
    private List<DlnaDevice> devices = new ArrayList();
    private MediaKind currentKind = MediaKind.VIDEOS;
    private List<MediaItem> mediaList = CollectionsKt.emptyList();
    private boolean newestFirst = true;
    private String searchTerm = "";
    private final DeviceAdapter deviceAdapter = new DeviceAdapter(new Function1<DlnaDevice, Unit>() { // from class: com.vinayak.toshibacast.MainActivity$deviceAdapter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DlnaDevice dlnaDevice) {
            invoke2(dlnaDevice);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DlnaDevice dev) {
            Intrinsics.checkNotNullParameter(dev, "dev");
            this.this$0.pickDevice(dev);
        }
    });
    private final MediaAdapter mediaAdapter = new MediaAdapter(this.currentKind, new Function1<MediaItem, Unit>() { // from class: com.vinayak.toshibacast.MainActivity$mediaAdapter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(MediaItem mediaItem) {
            invoke2(mediaItem);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(MediaItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.this$0.castItem(item);
        }
    });

    /* JADX INFO: renamed from: com.vinayak.toshibacast.MainActivity$loadMedia$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MainActivity this$0, List items) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(items, "$items");
            this$0.mediaList = items;
            this$0.mediaAdapter.submit(items);
            if (items.isEmpty()) {
                Snackbar.make(this$0.findViewById(R.id.mediaGrid), this$0.getString(R.string.no_media), -1).show();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final List<MediaItem> listQuery = MediaLoader.INSTANCE.query(MainActivity.this, MainActivity.this.currentKind, MainActivity.this.searchTerm, MainActivity.this.newestFirst);
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.vinayak.toshibacast.MainActivity$loadMedia$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.AnonymousClass1.invoke$lambda$0(mainActivity2, listQuery);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.vinayak.toshibacast.MainActivity$scan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "dev", "Lcom/vinayak/toshibacast/DlnaDevice;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final class C00281 extends Lambda implements Function1<DlnaDevice, Unit> {
        final /* synthetic */ TextView $status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00281(TextView textView) {
            super(1);
            this.$status = textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(DlnaDevice dev, MainActivity this$0, TextView textView) {
            Intrinsics.checkNotNullParameter(dev, "$dev");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            DlnaClient.Log.INSTANCE.d("found device: " + dev.getName() + " (" + dev.getIp() + ") ctrl=" + dev.getControlUrl());
            List<DlnaDevice> list = this$0.devices;
            boolean z = true;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (DlnaDevice dlnaDevice : list) {
                    if (Intrinsics.areEqual(dlnaDevice.getIp(), dev.getIp()) && Intrinsics.areEqual(dlnaDevice.getControlUrl(), dev.getControlUrl())) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                this$0.devices.add(dev);
                this$0.deviceAdapter.submit(this$0.devices);
                this$0.findViewById(R.id.deviceList).setVisibility(0);
                textView.setText(this$0.getString(R.string.devices_found, new Object[]{Integer.valueOf(this$0.devices.size())}));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DlnaDevice dlnaDevice) {
            invoke2(dlnaDevice);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final DlnaDevice dev) {
            Intrinsics.checkNotNullParameter(dev, "dev");
            MainActivity mainActivity = MainActivity.this;
            final MainActivity mainActivity2 = MainActivity.this;
            final TextView textView = this.$status;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.vinayak.toshibacast.MainActivity$scan$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.C00281.invoke$lambda$1(dev, mainActivity2, textView);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.vinayak.toshibacast.MainActivity$scan$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ MaterialButton $btnScan;
        final /* synthetic */ TextView $status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MaterialButton materialButton, TextView textView) {
            super(0);
            this.$btnScan = materialButton;
            this.$status = textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(MaterialButton materialButton, MainActivity this$0, TextView textView) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            materialButton.setEnabled(true);
            if (this$0.devices.isEmpty()) {
                textView.setText(this$0.getString(R.string.no_devices));
            }
            DlnaClient.Log.INSTANCE.d("scan done, devices=" + this$0.devices.size());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MainActivity mainActivity = MainActivity.this;
            final MaterialButton materialButton = this.$btnScan;
            final MainActivity mainActivity2 = MainActivity.this;
            final TextView textView = this.$status;
            mainActivity.runOnUiThread(new Runnable() { // from class: com.vinayak.toshibacast.MainActivity$scan$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.AnonymousClass2.invoke$lambda$0(materialButton, mainActivity2, textView);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.vinayak.toshibacast.MainActivity$stateReceiver$1] */
    public MainActivity() {
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda7
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.permLauncher$lambda$1(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.permLauncher = activityResultLauncherRegisterForActivityResult;
        this.stateReceiver = new BroadcastReceiver() { // from class: com.vinayak.toshibacast.MainActivity$stateReceiver$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String stringExtra = intent.getStringExtra(CastService.EXTRA_STATE);
                if (stringExtra == null) {
                }
                String stringExtra2 = intent.getStringExtra(CastService.EXTRA_TITLE);
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                switch (stringExtra.hashCode()) {
                    case -1941992146:
                        if (stringExtra.equals(CastService.STATE_PAUSED)) {
                            this.this$0.servicePlaying = false;
                            this.this$0.showNowPlaying(stringExtra2);
                            break;
                        }
                        break;
                    case -1166336595:
                        if (stringExtra.equals(CastService.STATE_STOPPED)) {
                            this.this$0.servicePlaying = false;
                            this.this$0.findViewById(R.id.nowPlaying).setVisibility(8);
                            break;
                        }
                        break;
                    case 224418830:
                        if (stringExtra.equals(CastService.STATE_PLAYING)) {
                            this.this$0.servicePlaying = true;
                            this.this$0.showNowPlaying(stringExtra2);
                        }
                        break;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void castItem(MediaItem item) {
        DlnaDevice dlnaDevice = this.selectedDevice;
        if (dlnaDevice == null) {
            Snackbar.make(findViewById(R.id.mediaGrid), getString(R.string.select_tv_first), 0).show();
            return;
        }
        DlnaClient.Log.INSTANCE.d("cast: " + item.getName() + " -> " + dlnaDevice.getName());
        this.currentItem = item;
        if (!this.overlayPromptShown && !Settings.canDrawOverlays(this)) {
            this.overlayPromptShown = true;
            promptOverlayPermission();
        }
        CastService.INSTANCE.startCast(this, dlnaDevice, item);
    }

    private final void installCrashLogger() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                MainActivity.installCrashLogger$lambda$12(defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installCrashLogger$lambda$12(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        Unit unit;
        List listTake;
        DlnaClient.Log.INSTANCE.d("!! CRASH on " + thread.getName() + ": " + th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && (listTake = ArraysKt.take(stackTrace, 25)) != null) {
            Iterator it = listTake.iterator();
            while (it.hasNext()) {
                DlnaClient.Log.INSTANCE.d("    at " + ((StackTraceElement) it.next()));
            }
        }
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadMedia() {
        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.scan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CastService.INSTANCE.control(this$0, this$0.servicePlaying ? CastService.ACTION_PAUSE : CastService.ACTION_RESUME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CastService.INSTANCE.control(this$0, CastService.ACTION_STOP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(MainActivity this$0, MaterialButton materialButton, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.newestFirst = !this$0.newestFirst;
        materialButton.setText(this$0.newestFirst ? "↓" : "↑");
        materialButton.setContentDescription(this$0.getString(this$0.newestFirst ? R.string.sort_newest : R.string.sort_oldest));
        this$0.loadMedia();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$8(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showLog();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void permLauncher$lambda$1(MainActivity this$0, Map map) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Set setEntrySet = map.entrySet();
        boolean z = false;
        if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            Toast.makeText(this$0, "Media permission needed to browse files", 1).show();
        } else {
            this$0.loadMedia();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickDevice(DlnaDevice dev) {
        this.selectedDevice = dev;
        this.deviceAdapter.setSelected(dev.getIp());
        ((TextView) findViewById(R.id.tvStatus)).setText("Connected: " + dev.getName() + " ✓");
        Snackbar.make(findViewById(R.id.mediaGrid), "TV selected: " + dev.getName(), -1).show();
        DlnaClient.Log.INSTANCE.d("selected device: " + dev.getName());
    }

    private final void promptOverlayPermission() {
        new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "Floating controller").setMessage((CharSequence) "Want a floating play/pause/stop pill that stays on screen while casting? Allow ToshibaCast to display over other apps.").setPositiveButton((CharSequence) "Allow", new DialogInterface.OnClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.promptOverlayPermission$lambda$10(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton((CharSequence) "Not now", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void promptOverlayPermission$lambda$10(MainActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this$0.getPackageName())));
        } catch (Exception e) {
            this$0.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void requestPermissionsAndLoad() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add("android.permission.READ_MEDIA_VIDEO");
            arrayList.add("android.permission.READ_MEDIA_IMAGES");
            arrayList.add("android.permission.READ_MEDIA_AUDIO");
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        } else {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (ContextCompat.checkSelfPermission(this, (String) next) != 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            loadMedia();
        } else {
            this.permLauncher.launch(arrayList3.toArray(new String[0]));
        }
    }

    private final void scan() {
        DlnaClient dlnaClient;
        TextView textView = (TextView) findViewById(R.id.tvStatus);
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.btnScan);
        textView.setText(getString(R.string.scanning));
        materialButton.setEnabled(false);
        this.devices.clear();
        this.deviceAdapter.submit(CollectionsKt.emptyList());
        this.deviceAdapter.setSelected(null);
        this.selectedDevice = null;
        findViewById(R.id.deviceList).setVisibility(8);
        DlnaClient dlnaClient2 = this.dlna;
        if (dlnaClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dlna");
            dlnaClient = null;
        } else {
            dlnaClient = dlnaClient2;
        }
        DlnaClient.discover$default(dlnaClient, 0L, new C00281(textView), new AnonymousClass2(materialButton, textView), 1, null);
    }

    private final void showLog() {
        String str = DlnaClient.Log.INSTANCE.read();
        new MaterialAlertDialogBuilder(this).setTitle((CharSequence) "Debug log").setMessage((CharSequence) (StringsKt.isBlank(str) ? "(empty)" : str)).setPositiveButton((CharSequence) "OK", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNowPlaying(String title) {
        int i;
        String mime;
        String mime2;
        String mime3;
        findViewById(R.id.nowPlaying).setVisibility(0);
        ((TextView) findViewById(R.id.nowLabel)).setText(title);
        ImageView imageView = (ImageView) findViewById(R.id.nowThumb);
        MediaItem mediaItem = this.currentItem;
        if ((mediaItem == null || (mime3 = mediaItem.getMime()) == null || !StringsKt.startsWith$default(mime3, "video", false, 2, (Object) null)) ? false : true) {
            i = R.drawable.ic_video;
        } else {
            if ((mediaItem == null || (mime2 = mediaItem.getMime()) == null || !StringsKt.startsWith$default(mime2, "audio", false, 2, (Object) null)) ? false : true) {
                i = R.drawable.ic_music;
            } else {
                i = (mediaItem == null || (mime = mediaItem.getMime()) == null || !StringsKt.startsWith$default(mime, "image", false, 2, (Object) null)) ? false : true ? R.drawable.ic_photo : R.drawable.ic_tv;
            }
        }
        imageView.setImageResource(i);
        ((ImageButton) findViewById(R.id.btnPause)).setImageResource(this.servicePlaying ? R.drawable.ic_pause : R.drawable.ic_play);
        SeekBar seekBar = (SeekBar) findViewById(R.id.nowSeek);
        seekBar.setProgress(0);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.vinayak.toshibacast.MainActivity.showNowPlaying.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        DlnaClient.Log.INSTANCE.init(this);
        DlnaClient.Log.INSTANCE.d("app started");
        installCrashLogger();
        this.dlna = new DlnaClient(this);
        MaterialButton materialButton = (MaterialButton) findViewById(R.id.btnScan);
        ImageButton imageButton = (ImageButton) findViewById(R.id.btnPause);
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.btnStop);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.deviceList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.deviceAdapter);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.mediaGrid);
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView2.setAdapter(this.mediaAdapter);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$5(this.f$0, view);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$6(this.f$0, view);
            }
        });
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.vinayak.toshibacast.MainActivity.onCreate.6
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                MediaKind mediaKind;
                MainActivity mainActivity = MainActivity.this;
                Integer numValueOf = tab != null ? Integer.valueOf(tab.getPosition()) : null;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    mediaKind = MediaKind.VIDEOS;
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    mediaKind = MediaKind.PHOTOS;
                } else {
                    mediaKind = (numValueOf != null && numValueOf.intValue() == 2) ? MediaKind.MUSIC : MediaKind.VIDEOS;
                }
                mainActivity.currentKind = mediaKind;
                MainActivity.this.loadMedia();
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }
        });
        TabLayout.Tab tabAt = tabLayout.getTabAt(0);
        if (tabAt != null) {
            tabAt.select();
        }
        ((EditText) findViewById(R.id.searchBox)).addTextChangedListener(new TextWatcher() { // from class: com.vinayak.toshibacast.MainActivity.onCreate.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string;
                String string2;
                MainActivity mainActivity = MainActivity.this;
                if (s == null || (string2 = s.toString()) == null || (string = StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                mainActivity.searchTerm = string;
                MainActivity.this.loadMedia();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }
        });
        final MaterialButton materialButton2 = (MaterialButton) findViewById(R.id.btnSort);
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$7(this.f$0, materialButton2, view);
            }
        });
        ((TextView) findViewById(R.id.title)).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.vinayak.toshibacast.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MainActivity.onCreate$lambda$8(this.f$0, view);
            }
        });
        requestPermissionsAndLoad();
        scan();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            unregisterReceiver(this.stateReceiver);
        } catch (Exception e) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter(CastService.ACTION_STATE);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.stateReceiver, intentFilter, 4);
        } else {
            registerReceiver(this.stateReceiver, intentFilter);
        }
    }
}
