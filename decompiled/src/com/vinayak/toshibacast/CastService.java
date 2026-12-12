package com.vinayak.toshibacast;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.provider.Settings;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0018\u0018\u0000 I2\u00020\u0001:\u0001IB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0012H\u0002J\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0012H\u0002J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\nH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002J\u0014\u0010)\u001a\u0004\u0018\u00010*2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010+\u001a\u00020\u001fH\u0016J\b\u0010,\u001a\u00020\u001fH\u0016J\"\u0010-\u001a\u00020.2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.H\u0016J\b\u00101\u001a\u00020\u001fH\u0002J\u0010\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020\u001fH\u0002J\u0016\u00106\u001a\u00020\u001f2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001f08H\u0002J\b\u00109\u001a\u00020\u001fH\u0002J\u0010\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u0012H\u0002J\u0010\u0010<\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u0012H\u0002J\b\u0010=\u001a\u00020\u001fH\u0002J\b\u0010>\u001a\u00020\u001fH\u0002J\b\u0010?\u001a\u00020\u001fH\u0002J\b\u0010@\u001a\u00020\u001fH\u0002J0\u0010A\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\n2\u0006\u0010H\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/vinayak/toshibacast/CastService;", "Landroid/app/Service;", "()V", "bubbleView", "Landroid/view/View;", "device", "Lcom/vinayak/toshibacast/DlnaDevice;", "dlna", "Lcom/vinayak/toshibacast/DlnaClient;", "durationSec", "", "expanded", "", "item", "Lcom/vinayak/toshibacast/MediaItem;", "overlayParams", "Landroid/view/WindowManager$LayoutParams;", "overlayTitle", "", "overlayView", "playing", "pollHandler", "Landroid/os/Handler;", "pollRunnable", "com/vinayak/toshibacast/CastService$pollRunnable$1", "Lcom/vinayak/toshibacast/CastService$pollRunnable$1;", "server", "Lcom/vinayak/toshibacast/MediaServer;", "wm", "Landroid/view/WindowManager;", "broadcastState", "", CastService.EXTRA_STATE, "buildDidlMeta", "url", "doCast", "intent", "Landroid/content/Intent;", "fmtMin", "sec", "installCrashLogger", "onBind", "Landroid/os/IBinder;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "pollPosition", "refreshPauseIcon", "btn", "Landroid/widget/ImageButton;", "removeOverlay", "runOnMain", "block", "Lkotlin/Function0;", "showBubble", "showOverlay", CastService.EXTRA_TITLE, "startForegroundCompat", "startPolling", "stopCast", "stopPolling", "updateOverlayButtons", "updateSeek", "seek", "Landroid/widget/SeekBar;", "curTv", "Landroid/widget/TextView;", "durTv", "rel", "dur", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class CastService extends Service {
    public static final String ACTION_CAST = "com.vinayak.toshibacast.CAST";
    public static final String ACTION_PAUSE = "com.vinayak.toshibacast.PAUSE";
    public static final String ACTION_RESUME = "com.vinayak.toshibacast.RESUME";
    public static final String ACTION_STATE = "com.vinayak.toshibacast.STATE";
    public static final String ACTION_STOP = "com.vinayak.toshibacast.STOP";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_DEV_BASE = "dev_base";
    public static final String EXTRA_DEV_CTRL = "dev_ctrl";
    public static final String EXTRA_DEV_EVENT = "dev_event";
    public static final String EXTRA_DEV_IP = "dev_ip";
    public static final String EXTRA_DEV_MODEL = "dev_model";
    public static final String EXTRA_DEV_NAME = "dev_name";
    public static final String EXTRA_DEV_RC_CTRL = "dev_rc_ctrl";
    public static final String EXTRA_DEV_RC_SVC = "dev_rc_svc";
    public static final String EXTRA_DEV_SVC = "dev_svc";
    public static final String EXTRA_ITEM_DUR = "item_dur";
    public static final String EXTRA_ITEM_MIME = "item_mime";
    public static final String EXTRA_ITEM_NAME = "item_name";
    public static final String EXTRA_ITEM_SIZE = "item_size";
    public static final String EXTRA_ITEM_URI = "item_uri";
    public static final String EXTRA_STATE = "state";
    public static final String EXTRA_TITLE = "title";
    public static final String STATE_PAUSED = "PAUSED";
    public static final String STATE_PLAYING = "PLAYING";
    public static final String STATE_STOPPED = "STOPPED";
    private View bubbleView;
    private DlnaDevice device;
    private DlnaClient dlna;
    private long durationSec;
    private boolean expanded;
    private MediaItem item;
    private WindowManager.LayoutParams overlayParams;
    private View overlayView;
    private boolean playing;
    private Handler pollHandler;
    private MediaServer server;
    private WindowManager wm;
    private String overlayTitle = "";
    private final CastService$pollRunnable$1 pollRunnable = new Runnable() { // from class: com.vinayak.toshibacast.CastService$pollRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            this.this$0.pollPosition();
            Handler handler = this.this$0.pollHandler;
            if (handler != null) {
                handler.postDelayed(this, 1000L);
            }
        }
    };

    /* JADX INFO: compiled from: CastService.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0004J\u001e\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/vinayak/toshibacast/CastService$Companion;", "", "()V", "ACTION_CAST", "", "ACTION_PAUSE", "ACTION_RESUME", "ACTION_STATE", "ACTION_STOP", "EXTRA_DEV_BASE", "EXTRA_DEV_CTRL", "EXTRA_DEV_EVENT", "EXTRA_DEV_IP", "EXTRA_DEV_MODEL", "EXTRA_DEV_NAME", "EXTRA_DEV_RC_CTRL", "EXTRA_DEV_RC_SVC", "EXTRA_DEV_SVC", "EXTRA_ITEM_DUR", "EXTRA_ITEM_MIME", "EXTRA_ITEM_NAME", "EXTRA_ITEM_SIZE", "EXTRA_ITEM_URI", "EXTRA_STATE", "EXTRA_TITLE", "STATE_PAUSED", "STATE_PLAYING", "STATE_STOPPED", "control", "", "context", "Landroid/content/Context;", "action", "startCast", "device", "Lcom/vinayak/toshibacast/DlnaDevice;", "item", "Lcom/vinayak/toshibacast/MediaItem;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void control(Context context, String action) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            Intent action2 = new Intent(context, (Class<?>) CastService.class).setAction(action);
            Intrinsics.checkNotNullExpressionValue(action2, "setAction(...)");
            ContextCompat.startForegroundService(context, action2);
        }

        public final void startCast(Context context, DlnaDevice device, MediaItem item) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(item, "item");
            Intent action = new Intent(context, (Class<?>) CastService.class).setAction(CastService.ACTION_CAST);
            Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
            action.putExtra(CastService.EXTRA_DEV_NAME, device.getName());
            action.putExtra(CastService.EXTRA_DEV_MODEL, device.getModel());
            action.putExtra(CastService.EXTRA_DEV_BASE, device.getBaseUrl());
            action.putExtra(CastService.EXTRA_DEV_CTRL, device.getControlUrl());
            String eventUrl = device.getEventUrl();
            if (eventUrl == null) {
                eventUrl = "";
            }
            action.putExtra(CastService.EXTRA_DEV_EVENT, eventUrl);
            action.putExtra(CastService.EXTRA_DEV_IP, device.getIp());
            action.putExtra(CastService.EXTRA_DEV_SVC, device.getServiceType());
            action.putExtra(CastService.EXTRA_DEV_RC_CTRL, device.getRcControlUrl());
            action.putExtra(CastService.EXTRA_DEV_RC_SVC, device.getRcServiceType());
            action.putExtra(CastService.EXTRA_ITEM_URI, item.getUri().toString());
            action.putExtra(CastService.EXTRA_ITEM_NAME, item.getName());
            action.putExtra(CastService.EXTRA_ITEM_MIME, item.getMime());
            action.putExtra(CastService.EXTRA_ITEM_SIZE, item.getSize());
            action.putExtra(CastService.EXTRA_ITEM_DUR, item.getDurationMs());
            ContextCompat.startForegroundService(context, action);
        }
    }

    private final void broadcastState() {
        broadcastState(this.playing ? STATE_PLAYING : STATE_PAUSED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void broadcastState(String state) {
        String name;
        Intent intent = new Intent(ACTION_STATE);
        intent.setPackage(getPackageName());
        intent.putExtra(EXTRA_STATE, state);
        MediaItem mediaItem = this.item;
        if (mediaItem == null || (name = mediaItem.getName()) == null) {
            name = "";
        }
        intent.putExtra(EXTRA_TITLE, name);
        sendBroadcast(intent);
        DlnaClient.Log.INSTANCE.d("state broadcast: " + state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildDidlMeta(MediaItem item, String url) {
        String str;
        String str2;
        CastService$buildDidlMeta$esc$1 castService$buildDidlMeta$esc$1 = new Function1<String, String>() { // from class: com.vinayak.toshibacast.CastService$buildDidlMeta$esc$1
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(s, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), "'", "&apos;", false, 4, (Object) null);
            }
        };
        String strInvoke = castService$buildDidlMeta$esc$1.invoke(item.getName());
        if (StringsKt.startsWith$default(item.getMime(), "video", false, 2, (Object) null)) {
            str = "object.item.videoItem";
        } else if (StringsKt.startsWith$default(item.getMime(), "image", false, 2, (Object) null)) {
            str = "object.item.imageItem";
        } else {
            str = StringsKt.startsWith$default(item.getMime(), "audio", false, 2, (Object) null) ? "object.item.audioItem" : "object.item";
        }
        String str3 = "http-get:*:" + ((Object) castService$buildDidlMeta$esc$1.invoke(item.getMime())) + ":*";
        String str4 = "";
        if (item.getDurationMs() > 0) {
            long durationMs = item.getDurationMs() / ((long) 1000);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            long j = 3600;
            long j2 = 60;
            str2 = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(durationMs / j), Long.valueOf((durationMs % j) / j2), Long.valueOf(durationMs % j2)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        } else {
            str2 = "";
        }
        if (item.getSize() > 0) {
            str4 = " size=\"" + item.getSize() + "\"";
        }
        return "<DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\" xmlns:dlna=\"urn:schemas-dlna-org:metadata-1-0/\" xmlns:sec=\"http://www.sec.co.kr/\"><item id=\"0\" parentID=\"0\" restricted=\"1\"><dc:title>" + strInvoke + "</dc:title><upnp:class>" + str + "</upnp:class>" + (str2.length() > 0 ? "<res protocolInfo=\"" + str3 + "\" duration=\"" + str2 + "\"" + str4 + ">" + url + "</res>" : "<res protocolInfo=\"" + str3 + "\"" + str4 + ">" + url + "</res>") + "</item></DIDL-Lite>";
    }

    private final void doCast(Intent intent) {
        String stringExtra = intent.getStringExtra(EXTRA_DEV_NAME);
        if (stringExtra == null) {
            stringExtra = "TV";
        }
        String str = stringExtra;
        String stringExtra2 = intent.getStringExtra(EXTRA_DEV_MODEL);
        String str2 = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = intent.getStringExtra(EXTRA_DEV_BASE);
        String str3 = stringExtra3 == null ? "" : stringExtra3;
        String stringExtra4 = intent.getStringExtra(EXTRA_DEV_CTRL);
        String str4 = stringExtra4 == null ? "" : stringExtra4;
        String stringExtra5 = intent.getStringExtra(EXTRA_DEV_EVENT);
        String str5 = (stringExtra5 == null || !(StringsKt.isBlank(stringExtra5) ^ true)) ? null : stringExtra5;
        String stringExtra6 = intent.getStringExtra(EXTRA_DEV_IP);
        String str6 = stringExtra6 == null ? "" : stringExtra6;
        String stringExtra7 = intent.getStringExtra(EXTRA_DEV_SVC);
        if (stringExtra7 == null) {
            stringExtra7 = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        String str7 = stringExtra7;
        String stringExtra8 = intent.getStringExtra(EXTRA_DEV_RC_CTRL);
        String str8 = stringExtra8 == null ? "" : stringExtra8;
        String stringExtra9 = intent.getStringExtra(EXTRA_DEV_RC_SVC);
        if (stringExtra9 == null) {
            stringExtra9 = "urn:schemas-upnp-org:service:RenderingControl:1";
        }
        final DlnaDevice dlnaDevice = new DlnaDevice(str, str2, str3, str4, str5, str6, str7, str8, stringExtra9);
        String stringExtra10 = intent.getStringExtra(EXTRA_ITEM_NAME);
        if (stringExtra10 == null) {
            stringExtra10 = "media";
        }
        String str9 = stringExtra10;
        Uri uri = Uri.parse(intent.getStringExtra(EXTRA_ITEM_URI));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String stringExtra11 = intent.getStringExtra(EXTRA_ITEM_MIME);
        final MediaItem mediaItem = new MediaItem(0L, str9, uri, stringExtra11 == null ? "" : stringExtra11, intent.getLongExtra(EXTRA_ITEM_SIZE, 0L), intent.getLongExtra(EXTRA_ITEM_DUR, 0L));
        this.device = dlnaDevice;
        this.item = mediaItem;
        DlnaClient.Log.INSTANCE.d("service cast: " + mediaItem.getName() + " -> " + dlnaDevice.getName());
        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.doCast.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MediaServer mediaServer = CastService.this.server;
                if (mediaServer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("server");
                    mediaServer = null;
                }
                mediaServer.serve(mediaItem.getUri(), mediaItem.getSize(), mediaItem.getMime());
                MediaServer mediaServer2 = CastService.this.server;
                if (mediaServer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("server");
                    mediaServer2 = null;
                }
                String strLocalIp = mediaServer2.localIp();
                MediaServer mediaServer3 = CastService.this.server;
                if (mediaServer3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("server");
                    mediaServer3 = null;
                }
                int iPort = mediaServer3.port();
                if (strLocalIp == null || iPort == 0) {
                    DlnaClient.Log.INSTANCE.d("cast blocked: ip=" + strLocalIp + " port=" + iPort);
                    CastService.this.broadcastState(CastService.STATE_STOPPED);
                    CastService.this.stopSelf();
                    return;
                }
                MediaServer mediaServer4 = CastService.this.server;
                if (mediaServer4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("server");
                    mediaServer4 = null;
                }
                String str10 = "http://" + strLocalIp + ":" + iPort + "/" + mediaServer4.getCurrentPath();
                DlnaClient.Log.INSTANCE.d("stream URL: " + str10 + " mime=" + mediaItem.getMime() + " size=" + mediaItem.getSize());
                String strBuildDidlMeta = CastService.this.buildDidlMeta(mediaItem, str10);
                DlnaClient dlnaClient = CastService.this.dlna;
                if (dlnaClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dlna");
                    dlnaClient = null;
                }
                boolean uri2 = dlnaClient.setUri(dlnaDevice, str10, strBuildDidlMeta);
                boolean zPlay$default = false;
                if (uri2) {
                    if (StringsKt.startsWith$default(mediaItem.getMime(), "image", false, 2, (Object) null)) {
                        DlnaClient dlnaClient2 = CastService.this.dlna;
                        if (dlnaClient2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlna");
                            dlnaClient2 = null;
                        }
                        if (!DlnaClient.play$default(dlnaClient2, dlnaDevice, 0.0f, 2, null)) {
                            DlnaClient.Log.INSTANCE.d("image Play rejected — photo likely still displayed");
                        }
                        zPlay$default = true;
                    } else {
                        DlnaClient dlnaClient3 = CastService.this.dlna;
                        if (dlnaClient3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlna");
                            dlnaClient3 = null;
                        }
                        zPlay$default = DlnaClient.play$default(dlnaClient3, dlnaDevice, 0.0f, 2, null);
                    }
                }
                final boolean z = zPlay$default;
                DlnaClient.Log.INSTANCE.d("setUri=" + uri2 + " play=" + z);
                CastService.this.playing = z;
                CastService castService = CastService.this;
                final CastService castService2 = CastService.this;
                final MediaItem mediaItem2 = mediaItem;
                castService.runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.doCast.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (z) {
                            castService2.showOverlay(mediaItem2.getName());
                            castService2.broadcastState(CastService.STATE_PLAYING);
                        } else {
                            castService2.broadcastState(CastService.STATE_STOPPED);
                            castService2.stopSelf();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fmtMin(long sec) {
        long j = 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(sec / j), Long.valueOf(sec % j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void installCrashLogger() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda4
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                CastService.installCrashLogger$lambda$1(defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installCrashLogger$lambda$1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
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
    public final void pollPosition() {
        DlnaDevice dlnaDevice = this.device;
        if (dlnaDevice == null) {
            return;
        }
        DlnaClient dlnaClient = this.dlna;
        if (dlnaClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dlna");
            dlnaClient = null;
        }
        final Pair<Long, Long> position = dlnaClient.getPosition(dlnaDevice);
        if (position == null) {
            return;
        }
        runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.pollPosition.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                View view = CastService.this.overlayView;
                if (view != null) {
                    CastService castService = CastService.this;
                    Pair<Long, Long> pair = position;
                    SeekBar seekBar = (SeekBar) view.findViewById(R.id.ovSeek);
                    TextView textView = (TextView) view.findViewById(R.id.ovCur);
                    TextView textView2 = (TextView) view.findViewById(R.id.ovDur);
                    Intrinsics.checkNotNull(seekBar);
                    Intrinsics.checkNotNull(textView);
                    Intrinsics.checkNotNull(textView2);
                    castService.updateSeek(seekBar, textView, textView2, pair.getFirst().longValue(), pair.getSecond().longValue());
                }
            }
        });
    }

    private final void refreshPauseIcon(ImageButton btn) {
        btn.setImageResource(this.playing ? R.drawable.ic_pause : R.drawable.ic_play);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeOverlay() {
        View view = this.overlayView;
        if (view != null) {
            try {
                WindowManager windowManager = this.wm;
                if (windowManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wm");
                    windowManager = null;
                }
                windowManager.removeView(view);
            } catch (Exception e) {
            }
        }
        this.overlayView = null;
        View view2 = this.bubbleView;
        if (view2 != null) {
            try {
                WindowManager windowManager2 = this.wm;
                if (windowManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wm");
                    windowManager2 = null;
                }
                windowManager2.removeView(view2);
            } catch (Exception e2) {
            }
        }
        this.bubbleView = null;
        this.overlayParams = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runOnMain(final Function0<Unit> block) {
        if (Build.VERSION.SDK_INT >= 33) {
            getMainExecutor().execute(new Runnable() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CastService.runOnMain$lambda$19(block);
                }
            });
        } else {
            new Handler(getMainLooper()).post(new Runnable() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CastService.runOnMain$lambda$20(block);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMain$lambda$19(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMain$lambda$20(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "$block");
        block.invoke();
    }

    private final void showBubble() {
        if (Settings.canDrawOverlays(this)) {
            removeOverlay();
            WindowManager windowManager = null;
            final View viewInflate = LayoutInflater.from(new ContextThemeWrapper(this, R.style.Theme_ToshibaCast)).inflate(R.layout.overlay_bubble, (ViewGroup) null);
            final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = 24;
            layoutParams.y = 160;
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    layoutParams.setBlurBehindRadius(28);
                } catch (Exception e) {
                }
            }
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda9
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CastService.showBubble$lambda$15(floatRef, floatRef2, intRef, layoutParams, intRef2, booleanRef, this, viewInflate, view, motionEvent);
                }
            });
            try {
                WindowManager windowManager2 = this.wm;
                if (windowManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wm");
                } else {
                    windowManager = windowManager2;
                }
                windowManager.addView(viewInflate, layoutParams);
                this.bubbleView = viewInflate;
                DlnaClient.Log.INSTANCE.d("bubble shown");
            } catch (Exception e2) {
                DlnaClient.Log.INSTANCE.d("bubble addView FAIL: " + e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showBubble$lambda$15(Ref.FloatRef downX, Ref.FloatRef downY, Ref.IntRef startX, WindowManager.LayoutParams params, Ref.IntRef startY, Ref.BooleanRef moved, final CastService this$0, View view, View view2, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(downX, "$downX");
        Intrinsics.checkNotNullParameter(downY, "$downY");
        Intrinsics.checkNotNullParameter(startX, "$startX");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(startY, "$startY");
        Intrinsics.checkNotNullParameter(moved, "$moved");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (motionEvent.getActionMasked()) {
            case 0:
                downX.element = motionEvent.getRawX();
                downY.element = motionEvent.getRawY();
                startX.element = params.x;
                startY.element = params.y;
                moved.element = false;
                return true;
            case 1:
                if (!moved.element) {
                    view.post(new Runnable() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CastService.showBubble$lambda$15$lambda$14(this.f$0);
                        }
                    });
                }
                return false;
            case 2:
                if (Math.abs(motionEvent.getRawX() - downX.element) > 8.0f || Math.abs(motionEvent.getRawY() - downY.element) > 8.0f) {
                    moved.element = true;
                }
                params.x = startX.element + ((int) (motionEvent.getRawX() - downX.element));
                params.y = startY.element + ((int) (motionEvent.getRawY() - downY.element));
                try {
                    WindowManager windowManager = this$0.wm;
                    if (windowManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("wm");
                        windowManager = null;
                    }
                    windowManager.updateViewLayout(view, params);
                    return true;
                } catch (Exception e) {
                    return true;
                }
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBubble$lambda$15$lambda$14(CastService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showOverlay(this$0.overlayTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOverlay(String title) {
        if (!Settings.canDrawOverlays(this)) {
            DlnaClient.Log.INSTANCE.d("overlay: no SYSTEM_ALERT_WINDOW permission");
            return;
        }
        removeOverlay();
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(this, R.style.Theme_ToshibaCast)).inflate(R.layout.overlay_view, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ovTitle);
        final ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.ovPause);
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(R.id.ovStop);
        final ImageButton imageButton3 = (ImageButton) viewInflate.findViewById(R.id.ovExpand);
        final View viewFindViewById = viewInflate.findViewById(R.id.ovSeekRow);
        final View viewFindViewById2 = viewInflate.findViewById(R.id.ovVolRow);
        final View viewFindViewById3 = viewInflate.findViewById(R.id.ovSpeedRow);
        final SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.ovSeek);
        final SeekBar seekBar2 = (SeekBar) viewInflate.findViewById(R.id.ovVol);
        final TextView textView2 = (TextView) viewInflate.findViewById(R.id.ovCur);
        final TextView textView3 = (TextView) viewInflate.findViewById(R.id.ovDur);
        final TextView textView4 = (TextView) viewInflate.findViewById(R.id.ovVolPct);
        textView.setText(title);
        this.overlayTitle = title;
        Intrinsics.checkNotNull(imageButton);
        refreshPauseIcon(imageButton);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastService.showOverlay$lambda$5(this.f$0, imageButton, view);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastService.showOverlay$lambda$6(this.f$0, view);
            }
        });
        ((ImageButton) viewInflate.findViewById(R.id.ovMinimize)).setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastService.showOverlay$lambda$7(this.f$0, view);
            }
        });
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastService.showOverlay$lambda$8(this.f$0, viewFindViewById, viewFindViewById2, booleanRef, viewFindViewById3, imageButton3, seekBar, textView2, textView3, seekBar2, textView4, view);
            }
        });
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.vinayak.toshibacast.CastService.showOverlay.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
                final DlnaDevice dlnaDevice = CastService.this.device;
                if (dlnaDevice == null) {
                    return;
                }
                long j = CastService.this.durationSec;
                if (j > 0) {
                    final long progress = (((long) (sb != null ? sb.getProgress() : 0)) * j) / ((long) 1000);
                    final CastService castService = CastService.this;
                    ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$5$onStopTrackingTouch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            DlnaClient dlnaClient = castService.dlna;
                            if (dlnaClient == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dlna");
                                dlnaClient = null;
                            }
                            dlnaClient.seek(dlnaDevice, progress);
                            DlnaClient dlnaClient2 = castService.dlna;
                            if (dlnaClient2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dlna");
                                dlnaClient2 = null;
                            }
                            DlnaClient.play$default(dlnaClient2, dlnaDevice, 0.0f, 2, null);
                        }
                    });
                    textView2.setText(CastService.this.fmtMin(progress));
                }
            }
        });
        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.showOverlay.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DlnaDevice dlnaDevice = CastService.this.device;
                if (dlnaDevice == null) {
                    return;
                }
                DlnaClient dlnaClient = CastService.this.dlna;
                if (dlnaClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dlna");
                    dlnaClient = null;
                }
                final Integer volume = dlnaClient.getVolume(dlnaDevice);
                if (volume != null) {
                    booleanRef.element = true;
                    CastService castService = CastService.this;
                    final SeekBar seekBar3 = seekBar2;
                    final TextView textView5 = textView4;
                    final View view = viewFindViewById2;
                    castService.runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.showOverlay.6.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            seekBar3.setProgress(volume.intValue());
                            textView5.setText(volume.toString());
                            view.setVisibility(0);
                        }
                    });
                }
            }
        });
        seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.vinayak.toshibacast.CastService.showOverlay.7
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                textView4.setText(String.valueOf(progress));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
                final DlnaDevice dlnaDevice = this.device;
                if (dlnaDevice == null) {
                    return;
                }
                final int progress = sb != null ? sb.getProgress() : 0;
                final CastService castService = this;
                ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$7$onStopTrackingTouch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        DlnaClient dlnaClient = castService.dlna;
                        if (dlnaClient == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlna");
                            dlnaClient = null;
                        }
                        dlnaClient.setVolume(dlnaDevice, progress);
                    }
                });
            }
        });
        SeekBar seekBar3 = (SeekBar) viewInflate.findViewById(R.id.ovSpeedSlider);
        final TextView textView5 = (TextView) viewInflate.findViewById(R.id.ovSpeedLabel);
        seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.vinayak.toshibacast.CastService.showOverlay.8
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                final DlnaDevice dlnaDevice;
                final float f = ((progress / 50.0f) * 2.5f) + 0.5f;
                TextView textView6 = textView5;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%.1fx", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView6.setText(str);
                if (!fromUser || (dlnaDevice = this.device) == null) {
                    return;
                }
                final CastService castService = this;
                ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$8$onProgressChanged$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        DlnaClient dlnaClient = castService.dlna;
                        if (dlnaClient == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dlna");
                            dlnaClient = null;
                        }
                        final boolean zPlay = dlnaClient.play(dlnaDevice, f);
                        DlnaClient.Log.INSTANCE.d("speed " + f + " ok=" + zPlay);
                        CastService castService2 = castService;
                        final CastService castService3 = castService;
                        final float f2 = f;
                        castService2.runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$8$onProgressChanged$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                if (zPlay) {
                                    return;
                                }
                                Toast.makeText(castService3, "TV may not support speed " + f2, 0).show();
                            }
                        });
                    }
                });
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
            }
        });
        seekBar3.setProgress(20);
        textView5.setText("1.0x");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        layoutParams.gravity = 8388659;
        layoutParams.x = 24;
        layoutParams.y = 160;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                layoutParams.setBlurBehindRadius(28);
            } catch (Exception e) {
            }
        }
        this.overlayParams = layoutParams;
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        View viewFindViewById4 = viewInflate.findViewById(R.id.ovGrip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        showOverlay$attachDrag(floatRef, floatRef2, intRef, layoutParams, intRef2, this, viewInflate, viewFindViewById4);
        Intrinsics.checkNotNull(textView);
        showOverlay$attachDrag(floatRef, floatRef2, intRef, layoutParams, intRef2, this, viewInflate, textView);
        try {
            WindowManager windowManager = this.wm;
            if (windowManager == null) {
                try {
                    Intrinsics.throwUninitializedPropertyAccessException("wm");
                    windowManager = null;
                } catch (Exception e2) {
                    e = e2;
                    DlnaClient.Log.INSTANCE.d("overlay addView FAIL: " + e);
                }
            }
            try {
                windowManager.addView(viewInflate, layoutParams);
                this.overlayView = viewInflate;
                DlnaClient.Log.INSTANCE.d("overlay shown");
            } catch (Exception e3) {
                e = e3;
                DlnaClient.Log.INSTANCE.d("overlay addView FAIL: " + e);
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    private static final void showOverlay$applyExpanded(View view, CastService castService, View view2, Ref.BooleanRef booleanRef, View view3, ImageButton imageButton) {
        view.setVisibility(castService.expanded ? 0 : 8);
        view2.setVisibility((castService.expanded && booleanRef.element) ? 0 : 8);
        view3.setVisibility(castService.expanded ? 0 : 8);
        imageButton.setImageResource(castService.expanded ? R.drawable.ic_collapse : R.drawable.ic_expand);
    }

    private static final void showOverlay$attachDrag(final Ref.FloatRef floatRef, final Ref.FloatRef floatRef2, final Ref.IntRef intRef, final WindowManager.LayoutParams layoutParams, final Ref.IntRef intRef2, final CastService castService, final View view, View view2) {
        view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.vinayak.toshibacast.CastService$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return CastService.showOverlay$attachDrag$lambda$10(floatRef, floatRef2, intRef, layoutParams, intRef2, castService, view, view3, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showOverlay$attachDrag$lambda$10(Ref.FloatRef downX, Ref.FloatRef downY, Ref.IntRef startX, WindowManager.LayoutParams params, Ref.IntRef startY, CastService this$0, View view, View view2, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(downX, "$downX");
        Intrinsics.checkNotNullParameter(downY, "$downY");
        Intrinsics.checkNotNullParameter(startX, "$startX");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(startY, "$startY");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        switch (motionEvent.getActionMasked()) {
            case 0:
                downX.element = motionEvent.getRawX();
                downY.element = motionEvent.getRawY();
                startX.element = params.x;
                startY.element = params.y;
                return true;
            case 1:
            default:
                return false;
            case 2:
                params.x = startX.element + ((int) (motionEvent.getRawX() - downX.element));
                params.y = startY.element + ((int) (motionEvent.getRawY() - downY.element));
                try {
                    WindowManager windowManager = this$0.wm;
                    if (windowManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("wm");
                        windowManager = null;
                    }
                    windowManager.updateViewLayout(view, params);
                    return true;
                } catch (Exception e) {
                    return true;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$5(final CastService this$0, ImageButton imageButton, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final DlnaDevice dlnaDevice = this$0.device;
        if (dlnaDevice == null) {
            return;
        }
        if (this$0.playing) {
            ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DlnaClient dlnaClient = this.this$0.dlna;
                    if (dlnaClient == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dlna");
                        dlnaClient = null;
                    }
                    dlnaClient.pause(dlnaDevice);
                }
            });
            this$0.playing = false;
        } else {
            ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DlnaClient dlnaClient = this.this$0.dlna;
                    if (dlnaClient == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dlna");
                        dlnaClient = null;
                    }
                    DlnaClient.play$default(dlnaClient, dlnaDevice, 0.0f, 2, null);
                }
            });
            this$0.playing = true;
        }
        Intrinsics.checkNotNull(imageButton);
        this$0.refreshPauseIcon(imageButton);
        this$0.broadcastState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$6(CastService this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stopCast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$7(CastService this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBubble();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$8(final CastService this$0, View view, View view2, Ref.BooleanRef volumeSupported, View view3, ImageButton imageButton, final SeekBar seekBar, final TextView textView, final TextView textView2, final SeekBar seekBar2, final TextView textView3, View view4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(volumeSupported, "$volumeSupported");
        this$0.expanded = !this$0.expanded;
        showOverlay$applyExpanded(view, this$0, view2, volumeSupported, view3, imageButton);
        if (!this$0.expanded) {
            this$0.stopPolling();
        } else {
            this$0.startPolling();
            ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DlnaDevice dlnaDevice = this.this$0.device;
                    if (dlnaDevice == null) {
                        return;
                    }
                    DlnaClient dlnaClient = this.this$0.dlna;
                    DlnaClient dlnaClient2 = null;
                    if (dlnaClient == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dlna");
                        dlnaClient = null;
                    }
                    final Pair<Long, Long> position = dlnaClient.getPosition(dlnaDevice);
                    DlnaClient dlnaClient3 = this.this$0.dlna;
                    if (dlnaClient3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dlna");
                    } else {
                        dlnaClient2 = dlnaClient3;
                    }
                    final Integer volume = dlnaClient2.getVolume(dlnaDevice);
                    CastService castService = this.this$0;
                    final CastService castService2 = this.this$0;
                    final SeekBar seekBar3 = seekBar;
                    final TextView textView4 = textView;
                    final TextView textView5 = textView2;
                    final SeekBar seekBar4 = seekBar2;
                    final TextView textView6 = textView3;
                    castService.runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$showOverlay$4$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Pair<Long, Long> pair = position;
                            if (pair != null) {
                                CastService castService3 = castService2;
                                SeekBar seekBar5 = seekBar3;
                                TextView textView7 = textView4;
                                TextView textView8 = textView5;
                                Intrinsics.checkNotNull(seekBar5);
                                Intrinsics.checkNotNull(textView7);
                                Intrinsics.checkNotNull(textView8);
                                castService3.updateSeek(seekBar5, textView7, textView8, pair.getFirst().longValue(), pair.getSecond().longValue());
                            }
                            Integer num = volume;
                            if (num != null) {
                                SeekBar seekBar6 = seekBar4;
                                TextView textView9 = textView6;
                                int iIntValue = num.intValue();
                                seekBar6.setProgress(iIntValue);
                                textView9.setText(String.valueOf(iIntValue));
                            }
                        }
                    });
                }
            });
        }
    }

    private final void startForegroundCompat(String title) {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel("cast", "Casting", 2);
        notificationChannel.setDescription("Active cast session");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        Notification notificationBuild = new NotificationCompat.Builder(this, "cast").setSmallIcon(R.drawable.ic_notif_tv).setContentTitle("ToshibaCast").setContentText("Casting: " + title).setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592)).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        startForeground(1, notificationBuild);
    }

    private final void startPolling() {
        stopPolling();
        this.pollHandler = new Handler(getMainLooper());
        Handler handler = this.pollHandler;
        if (handler != null) {
            handler.postDelayed(this.pollRunnable, 1000L);
        }
    }

    private final void stopCast() {
        final DlnaDevice dlnaDevice = this.device;
        if (dlnaDevice != null) {
            ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$stopCast$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DlnaClient dlnaClient = this.this$0.dlna;
                    if (dlnaClient == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dlna");
                        dlnaClient = null;
                    }
                    dlnaClient.stop(dlnaDevice);
                }
            });
        }
        this.playing = false;
        runOnMain(new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService.stopCast.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CastService.this.removeOverlay();
                CastService.this.broadcastState(CastService.STATE_STOPPED);
                CastService.this.stopForeground(1);
                CastService.this.stopSelf();
            }
        });
    }

    private final void stopPolling() {
        Handler handler = this.pollHandler;
        if (handler != null) {
            handler.removeCallbacks(this.pollRunnable);
        }
        this.pollHandler = null;
    }

    private final void updateOverlayButtons() {
        ImageButton imageButton;
        View view = this.overlayView;
        if (view == null || (imageButton = (ImageButton) view.findViewById(R.id.ovPause)) == null) {
            return;
        }
        refreshPauseIcon(imageButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSeek(SeekBar seek, TextView curTv, TextView durTv, long rel, long dur) {
        this.durationSec = dur;
        if (dur > 0) {
            seek.setMax(1000);
            seek.setProgress((int) ((((long) 1000) * rel) / dur));
        }
        curTv.setText(fmtMin(rel));
        durTv.setText(fmtMin(dur));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.dlna = new DlnaClient(this);
        this.server = new MediaServer(this);
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.wm = (WindowManager) systemService;
        installCrashLogger();
    }

    @Override // android.app.Service
    public void onDestroy() {
        removeOverlay();
        MediaServer mediaServer = this.server;
        if (mediaServer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("server");
            mediaServer = null;
        }
        mediaServer.stop();
        super.onDestroy();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            return 2;
        }
        switch (action.hashCode()) {
            case -1910236703:
                if (action.equals(ACTION_PAUSE)) {
                    final DlnaDevice dlnaDevice = this.device;
                    if (dlnaDevice != null) {
                        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$onStartCommand$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                DlnaClient dlnaClient = this.this$0.dlna;
                                if (dlnaClient == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("dlna");
                                    dlnaClient = null;
                                }
                                dlnaClient.pause(dlnaDevice);
                            }
                        });
                    }
                    this.playing = false;
                    updateOverlayButtons();
                    broadcastState();
                    break;
                }
                break;
            case 973099394:
                if (action.equals(ACTION_RESUME)) {
                    final DlnaDevice dlnaDevice2 = this.device;
                    if (dlnaDevice2 != null) {
                        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.CastService$onStartCommand$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                DlnaClient dlnaClient = this.this$0.dlna;
                                if (dlnaClient == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("dlna");
                                    dlnaClient = null;
                                }
                                DlnaClient.play$default(dlnaClient, dlnaDevice2, 0.0f, 2, null);
                            }
                        });
                    }
                    this.playing = true;
                    updateOverlayButtons();
                    broadcastState();
                    break;
                }
                break;
            case 1046370772:
                if (action.equals(ACTION_CAST)) {
                    String stringExtra = intent.getStringExtra(EXTRA_ITEM_NAME);
                    if (stringExtra == null) {
                        stringExtra = "Casting…";
                    }
                    startForegroundCompat(stringExtra);
                    doCast(intent);
                }
                break;
            case 1046865559:
                if (action.equals(ACTION_STOP)) {
                    stopCast();
                    break;
                }
                break;
        }
        return 2;
    }
}
