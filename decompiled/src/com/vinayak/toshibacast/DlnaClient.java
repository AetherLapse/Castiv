package com.vinayak.toshibacast;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.google.android.material.card.MaterialCardViewHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: DlnaClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001BB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0019J\u0015\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dH\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u00192\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001dH\u0002J\u000e\u0010+\u001a\u00020,2\u0006\u0010!\u001a\u00020\u0019J\u0018\u0010-\u001a\u00020,2\u0006\u0010!\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/J\u001f\u00100\u001a\u0004\u0018\u00010\u00162\u0006\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001dH\u0002¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020,2\u0006\u0010!\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0016J\"\u00106\u001a\u00020,2\u0006\u0010!\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u001d2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001dJ\u0016\u00109\u001a\u00020,2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010:\u001a\u00020#J \u0010;\u001a\u00020,2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001dH\u0002J*\u0010>\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001dH\u0002J*\u0010@\u001a\u0004\u0018\u00010\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001dH\u0002J\u000e\u0010A\u001a\u00020,2\u0006\u0010!\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0018\u00010\u0006R\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011¨\u0006C"}, d2 = {"Lcom/vinayak/toshibacast/DlnaClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "multicastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "getMulticastLock", "()Landroid/net/wifi/WifiManager$MulticastLock;", "multicastLock$delegate", "Lkotlin/Lazy;", "socket", "Ljava/net/DatagramSocket;", "wifiNetwork", "Landroid/net/Network;", "getWifiNetwork", "()Landroid/net/Network;", "wifiNetwork$delegate", "discover", "", "timeoutMs", "", "onDevice", "Lkotlin/Function1;", "Lcom/vinayak/toshibacast/DlnaDevice;", "onDone", "Lkotlin/Function0;", "fmtHms", "", "total", "getPosition", "Lkotlin/Pair;", "device", "getVolume", "", "(Lcom/vinayak/toshibacast/DlnaDevice;)Ljava/lang/Integer;", "openHttp", "Ljava/net/HttpURLConnection;", "url", "parseDescription", "location", "ip", "pause", "", "play", "speed", "", "regexTime", "xml", "tag", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "seek", "seconds", "setUri", "uri", "metaXml", "setVolume", "volume", "soap", "action", "body", "soapRaw", "svc", "soapRawUrl", "stop", "Log", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class DlnaClient {
    private final Context context;

    /* JADX INFO: renamed from: multicastLock$delegate, reason: from kotlin metadata */
    private final Lazy multicastLock;
    private DatagramSocket socket;

    /* JADX INFO: renamed from: wifiNetwork$delegate, reason: from kotlin metadata */
    private final Lazy wifiNetwork;

    /* JADX INFO: compiled from: DlnaClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/vinayak/toshibacast/DlnaClient$Log;", "", "()V", "file", "Ljava/io/File;", "d", "", NotificationCompat.CATEGORY_MESSAGE, "", "init", "context", "Landroid/content/Context;", "read", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Log {
        public static final Log INSTANCE = new Log();
        private static File file;

        private Log() {
        }

        public final void d(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            String str = System.currentTimeMillis() + " " + msg + "\n";
            try {
                File file2 = file;
                if (file2 != null) {
                    FilesKt.appendText$default(file2, str, null, 2, null);
                }
            } catch (Exception e) {
            }
            android.util.Log.d("ToshibaCast", msg);
        }

        public final void init(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (file == null) {
                file = new File(context.getExternalFilesDir(null), "toshibacast.log");
            }
        }

        public final String read() {
            String text$default;
            try {
                File file2 = file;
                return (file2 == null || (text$default = FilesKt.readText$default(file2, null, 1, null)) == null) ? "" : text$default;
            } catch (Exception e) {
                return "";
            }
        }
    }

    public DlnaClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.multicastLock = LazyKt.lazy(new Function0<WifiManager.MulticastLock>() { // from class: com.vinayak.toshibacast.DlnaClient$multicastLock$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final WifiManager.MulticastLock invoke() {
                Object systemService = this.this$0.context.getApplicationContext().getSystemService("wifi");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager.MulticastLock multicastLockCreateMulticastLock = ((WifiManager) systemService).createMulticastLock("toshibacast");
                multicastLockCreateMulticastLock.setReferenceCounted(false);
                return multicastLockCreateMulticastLock;
            }
        });
        this.wifiNetwork = LazyKt.lazy(new Function0<Network>() { // from class: com.vinayak.toshibacast.DlnaClient$wifiNetwork$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Code duplicated, block: B:10:0x003e  */
            @Override // kotlin.jvm.functions.Function0
            public final Network invoke() {
                Network network;
                boolean z;
                try {
                    Object systemService = this.this$0.context.getApplicationContext().getSystemService("connectivity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    Network[] allNetworks = connectivityManager.getAllNetworks();
                    Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                    Network[] networkArr = allNetworks;
                    int length = networkArr.length;
                    for (int i = 0; i < length; i++) {
                        network = networkArr[i];
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                        if (networkCapabilities != null) {
                            z = true;
                            if (!networkCapabilities.hasTransport(1)) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            return network;
                        }
                    }
                    network = null;
                    return network;
                } catch (Exception e) {
                    return null;
                }
            }
        });
    }

    public static /* synthetic */ void discover$default(DlnaClient dlnaClient, long j, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 3500;
        }
        dlnaClient.discover(j, function1, function0);
    }

    private final String fmtHms(long total) {
        long j = 3600;
        long j2 = 60;
        String str = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(total / j), Long.valueOf((total % j) / j2), Long.valueOf(total % j2)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WifiManager.MulticastLock getMulticastLock() {
        return (WifiManager.MulticastLock) this.multicastLock.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Network getWifiNetwork() {
        return (Network) this.wifiNetwork.getValue();
    }

    private final HttpURLConnection openHttp(String url) throws IOException {
        HttpURLConnection httpURLConnection;
        URL url2 = new URL(url);
        Network wifiNetwork = getWifiNetwork();
        if (wifiNetwork != null) {
            try {
                URLConnection uRLConnectionOpenConnection = wifiNetwork.openConnection(url2);
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } catch (Exception e) {
                URLConnection uRLConnectionOpenConnection2 = url2.openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection2;
            }
        } else {
            URLConnection uRLConnectionOpenConnection3 = url2.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection3, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection3;
        }
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final DlnaDevice parseDescription(String location, String ip) {
        String str;
        String str2;
        String str3;
        char c;
        String str4;
        boolean z;
        boolean z2;
        String string;
        try {
            HttpURLConnection httpURLConnectionOpenHttp = openHttp(location);
            httpURLConnectionOpenHttp.setConnectTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
            httpURLConnectionOpenHttp.setReadTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
            httpURLConnectionOpenHttp.setRequestMethod("GET");
            InputStream inputStream = httpURLConnectionOpenHttp.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            String text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
            httpURLConnectionOpenHttp.disconnect();
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(text));
            String str5 = "";
            String str6 = "urn:schemas-upnp-org:service:AVTransport:1";
            boolean z3 = false;
            String str7 = "";
            boolean z4 = false;
            boolean z5 = false;
            String str8 = "";
            boolean z6 = false;
            String str9 = "urn:schemas-upnp-org:service:RenderingControl:1";
            String str10 = "";
            String str11 = "";
            String str12 = "";
            String str13 = "";
            while (xmlPullParserNewPullParser.getEventType() != 1) {
                HttpURLConnection httpURLConnection = httpURLConnectionOpenHttp;
                String str14 = text;
                XmlPullParserFactory xmlPullParserFactory = xmlPullParserFactoryNewInstance;
                switch (xmlPullParserNewPullParser.getEventType()) {
                    case 2:
                        String name = xmlPullParserNewPullParser.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (name2 != null) {
                            switch (name2.hashCode()) {
                                case -2010829484:
                                    name2.equals("modelName");
                                    str10 = name;
                                    break;
                                case -1928370289:
                                    name2.equals("serviceType");
                                    str10 = name;
                                    break;
                                case 107570761:
                                    if (!name2.equals("eventSubURL")) {
                                        str10 = name;
                                    } else {
                                        if (!z3) {
                                            z = false;
                                        } else if (str7.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        z5 = z;
                                        str10 = name;
                                    }
                                    break;
                                case 461933014:
                                    name2.equals("friendlyName");
                                    str10 = name;
                                    break;
                                case 637405906:
                                    if (!name2.equals("controlURL")) {
                                        str10 = name;
                                    } else {
                                        if (!z3) {
                                            z2 = false;
                                        } else if (str7.length() > 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        z4 = z2;
                                        str10 = name;
                                    }
                                    break;
                                case 1984153269:
                                    if (!name2.equals(NotificationCompat.CATEGORY_SERVICE)) {
                                        str10 = name;
                                    } else {
                                        z3 = true;
                                        str7 = "";
                                        str10 = name;
                                        continue;
                                    }
                                    break;
                                default:
                                    str10 = name;
                                    break;
                            }
                        } else {
                            str10 = name;
                        }
                        xmlPullParserNewPullParser.next();
                        httpURLConnectionOpenHttp = httpURLConnection;
                        text = str14;
                        xmlPullParserFactoryNewInstance = xmlPullParserFactory;
                        break;
                    case 3:
                        if (Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), NotificationCompat.CATEGORY_SERVICE)) {
                            z3 = false;
                            str7 = "";
                        }
                        z4 = false;
                        z5 = false;
                        str10 = "";
                        continue;
                        xmlPullParserNewPullParser.next();
                        httpURLConnectionOpenHttp = httpURLConnection;
                        text = str14;
                        xmlPullParserFactoryNewInstance = xmlPullParserFactory;
                        break;
                    case 4:
                        String text2 = xmlPullParserNewPullParser.getText();
                        if (text2 == null || (string = StringsKt.trim((CharSequence) text2).toString()) == null) {
                            string = "";
                        }
                        switch (str10.hashCode()) {
                            case -2010829484:
                                if (str10.equals("modelName")) {
                                    if (!StringsKt.isBlank(string)) {
                                        str11 = string;
                                    }
                                }
                                break;
                            case -1928370289:
                                if (str10.equals("serviceType")) {
                                    if (z3) {
                                        str7 = string;
                                    }
                                }
                                break;
                            case 107570761:
                                if (str10.equals("eventSubURL")) {
                                    if (z5 && StringsKt.isBlank(str12)) {
                                        str12 = string;
                                    }
                                }
                                break;
                            case 461933014:
                                if (str10.equals("friendlyName") && (!StringsKt.isBlank(string))) {
                                    str5 = string;
                                }
                                break;
                            case 637405906:
                                if (str10.equals("controlURL")) {
                                    if (z4) {
                                        if (StringsKt.contains$default((CharSequence) str7, (CharSequence) "AVTransport", false, 2, (Object) null) && StringsKt.isBlank(str8)) {
                                            str8 = string;
                                            str6 = str7;
                                            z6 = true;
                                        } else if (StringsKt.contains$default((CharSequence) str7, (CharSequence) "RenderingControl", false, 2, (Object) null) && StringsKt.isBlank(str13)) {
                                            str13 = string;
                                            str9 = str7;
                                        }
                                    }
                                }
                                break;
                            default:
                                break;
                        }
                        xmlPullParserNewPullParser.next();
                        httpURLConnectionOpenHttp = httpURLConnection;
                        text = str14;
                        xmlPullParserFactoryNewInstance = xmlPullParserFactory;
                        break;
                }
                str10 = str10;
                xmlPullParserNewPullParser.next();
                httpURLConnectionOpenHttp = httpURLConnection;
                text = str14;
                xmlPullParserFactoryNewInstance = xmlPullParserFactory;
            }
            if (!z6 || StringsKt.isBlank(str8)) {
                Log.INSTANCE.d("parse: no AVTransport found (ctrl='" + str8 + "' svc='" + str6 + "')");
                return null;
            }
            Log.INSTANCE.d("parse OK: svc='" + str6 + "' ctrl='" + str8 + "' rc='" + str13 + "' name='" + str5 + "'");
            URL url = new URL(location);
            if (StringsKt.startsWith$default(str8, "http", false, 2, (Object) null)) {
                str = "";
                str3 = str8;
            } else {
                String protocol = url.getProtocol();
                String host = url.getHost();
                if (url.getPort() > 0) {
                    str = "";
                    str2 = ":" + url.getPort();
                } else {
                    str = "";
                    str2 = str;
                }
                str3 = (protocol + "://" + host + str2) + (StringsKt.startsWith$default(str8, "/", false, 2, (Object) null) ? str8 : "/" + str8);
            }
            if (StringsKt.isBlank(str12)) {
                c = 2;
                str4 = null;
            } else if (StringsKt.startsWith$default(str12, "http", false, 2, (Object) null)) {
                str4 = str12;
                c = 2;
            } else {
                c = 2;
                str4 = (url.getProtocol() + "://" + url.getHost() + (url.getPort() > 0 ? ":" + url.getPort() : str)) + (StringsKt.startsWith$default(str12, "/", false, 2, (Object) null) ? str12 : "/" + str12);
            }
            String str15 = str5;
            if (StringsKt.isBlank(str15)) {
                str15 = "DLNA Device";
            }
            String str16 = str15;
            String str17 = url.getProtocol() + "://" + url.getHost() + (url.getPort() > 0 ? ":" + url.getPort() : str);
            if (!StringsKt.isBlank(str13)) {
                if (StringsKt.startsWith$default(str13, "http", false, 2, (Object) null)) {
                    str = str13;
                } else {
                    str = (url.getProtocol() + "://" + url.getHost() + (url.getPort() > 0 ? ":" + url.getPort() : str)) + (StringsKt.startsWith$default(str13, "/", false, 2, (Object) null) ? str13 : "/" + str13);
                }
            }
            return new DlnaDevice(str16, str11, str17, str3, str4, ip, str6, str, str9);
        } catch (Exception e) {
            return null;
        }
    }

    public static /* synthetic */ boolean play$default(DlnaClient dlnaClient, DlnaDevice dlnaDevice, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        return dlnaClient.play(dlnaDevice, f);
    }

    private final Long regexTime(String xml, String tag) {
        MatchResult matchResultFind$default = Regex.find$default(new Regex("<" + tag + ">(\\d+):(\\d+):(\\d+)</" + tag + ">"), xml, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(matchResultFind$default.getGroupValues().get(1));
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
        Long longOrNull2 = StringsKt.toLongOrNull(matchResultFind$default.getGroupValues().get(2));
        long jLongValue2 = longOrNull2 != null ? longOrNull2.longValue() : 0L;
        Long longOrNull3 = StringsKt.toLongOrNull(matchResultFind$default.getGroupValues().get(3));
        return Long.valueOf((((long) 3600) * jLongValue) + (((long) 60) * jLongValue2) + (longOrNull3 != null ? longOrNull3.longValue() : 0L));
    }

    public static /* synthetic */ boolean setUri$default(DlnaClient dlnaClient, DlnaDevice dlnaDevice, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return dlnaClient.setUri(dlnaDevice, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
    private final boolean soap(DlnaDevice device, String action, String body) {
        String text;
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        String str = serviceType;
        try {
            HttpURLConnection httpURLConnectionOpenHttp = openHttp(device.getControlUrl());
            httpURLConnectionOpenHttp.setRequestMethod("POST");
            httpURLConnectionOpenHttp.setConnectTimeout(5000);
            httpURLConnectionOpenHttp.setReadTimeout(8000);
            boolean z = true;
            httpURLConnectionOpenHttp.setDoOutput(true);
            httpURLConnectionOpenHttp.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
            httpURLConnectionOpenHttp.setRequestProperty("SOAPACTION", "\"" + str + "#" + action + "\"");
            String str2 = "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body>" + body + "</s:Body></s:Envelope>";
            OutputStream outputStream = httpURLConnectionOpenHttp.getOutputStream();
            try {
                byte[] bytes = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                int responseCode = httpURLConnectionOpenHttp.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    z = false;
                }
                if (!z) {
                    InputStream errorStream = httpURLConnectionOpenHttp.getErrorStream();
                    if (errorStream != null) {
                        Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
                        text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                        if (text == null) {
                            text = "";
                        }
                    } else {
                        text = "";
                    }
                    Log.INSTANCE.d("SOAP " + action + " -> " + responseCode + " " + text);
                }
                httpURLConnectionOpenHttp.disconnect();
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.INSTANCE.d("SOAP " + action + " EXC: " + e);
            return false;
        }
    }

    private final String soapRaw(DlnaDevice device, String svc, String action, String body) {
        return soapRawUrl(device.getControlUrl(), svc, action, body);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e0  */
    private final String soapRawUrl(String url, String svc, String action, String body) {
        String text;
        try {
            HttpURLConnection httpURLConnectionOpenHttp = openHttp(url);
            httpURLConnectionOpenHttp.setRequestMethod("POST");
            httpURLConnectionOpenHttp.setConnectTimeout(5000);
            httpURLConnectionOpenHttp.setReadTimeout(8000);
            boolean z = true;
            httpURLConnectionOpenHttp.setDoOutput(true);
            httpURLConnectionOpenHttp.setRequestProperty("Content-Type", "text/xml; charset=\"utf-8\"");
            httpURLConnectionOpenHttp.setRequestProperty("SOAPACTION", "\"" + svc + "#" + action + "\"");
            String str = "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body>" + body + "</s:Body></s:Envelope>";
            OutputStream outputStream = httpURLConnectionOpenHttp.getOutputStream();
            try {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                int responseCode = httpURLConnectionOpenHttp.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    z = false;
                }
                if (z) {
                    InputStream inputStream = httpURLConnectionOpenHttp.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                    String text2 = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                    httpURLConnectionOpenHttp.disconnect();
                    return text2;
                }
                InputStream errorStream = httpURLConnectionOpenHttp.getErrorStream();
                if (errorStream != null) {
                    Reader inputStreamReader2 = new InputStreamReader(errorStream, Charsets.UTF_8);
                    text = TextStreamsKt.readText(inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192));
                    if (text == null) {
                        text = "";
                    }
                } else {
                    text = "";
                }
                Log.INSTANCE.d("SOAP " + action + " -> " + responseCode + " " + text);
                httpURLConnectionOpenHttp.disconnect();
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.INSTANCE.d("SOAP " + action + " EXC: " + e);
            return null;
        }
    }

    public final void discover(final long timeoutMs, final Function1<? super DlnaDevice, Unit> onDevice, final Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDevice, "onDevice");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        ThreadsKt.thread((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : "ssdp", (31 & 16) != 0 ? -1 : 0, new Function0<Unit>() { // from class: com.vinayak.toshibacast.DlnaClient.discover.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                DatagramSocket datagramSocket;
                String next;
                String strSubstringAfter$default;
                String string;
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                try {
                    WifiManager.MulticastLock multicastLock = DlnaClient.this.getMulticastLock();
                    if (multicastLock != null) {
                        multicastLock.acquire();
                    }
                    datagramSocket = new DatagramSocket();
                    datagramSocket.setSoTimeout(MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION);
                    try {
                        Network wifiNetwork = DlnaClient.this.getWifiNetwork();
                        if (wifiNetwork != null) {
                            wifiNetwork.bindSocket(datagramSocket);
                        }
                    } catch (Exception e) {
                    }
                } catch (Exception e2) {
                    datagramSocket = null;
                }
                DlnaClient.this.socket = datagramSocket;
                if (datagramSocket == null) {
                    onDone.invoke();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() + timeoutMs;
                int i = 0;
                for (int i2 = 0; i2 < 3; i2++) {
                    try {
                        byte[] bytes = "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: urn:schemas-upnp-org:device:MediaRenderer:1\r\n\r\n".getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        datagramSocket.send(new DatagramPacket(bytes, "M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: urn:schemas-upnp-org:device:MediaRenderer:1\r\n\r\n".length(), InetAddress.getByName("239.255.255.250"), 1900));
                    } catch (Exception e3) {
                    }
                    try {
                        Thread.sleep(250L);
                    } catch (Exception e4) {
                    }
                }
                while (System.currentTimeMillis() < jCurrentTimeMillis) {
                    try {
                        byte[] bArr = new byte[8192];
                        DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
                        datagramSocket.receive(datagramPacket);
                        byte[] data = datagramPacket.getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        Iterator<String> it = StringsKt.lineSequence(new String(data, i, datagramPacket.getLength(), Charsets.UTF_8)).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!StringsKt.startsWith(next, "LOCATION:", true));
                        String str = next;
                        if (str == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str, ":", (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringAfter$default).toString()) == null) {
                            i = 0;
                        } else {
                            InetAddress address = datagramPacket.getAddress();
                            String hostAddress = address != null ? address.getHostAddress() : null;
                            if (hostAddress == null) {
                                i = 0;
                            } else {
                                String str2 = hostAddress;
                                String str3 = str2 + "|" + string;
                                if (concurrentHashMap.containsKey(str3)) {
                                    i = 0;
                                } else {
                                    DlnaDevice description = DlnaClient.this.parseDescription(string, str2);
                                    if (description != null) {
                                        concurrentHashMap.put(str3, description);
                                        onDevice.invoke(description);
                                        i = 0;
                                    } else {
                                        i = 0;
                                    }
                                }
                            }
                        }
                    } catch (SocketTimeoutException e5) {
                        i = 0;
                    } catch (Exception e6) {
                        i = 0;
                    }
                }
                try {
                    datagramSocket.close();
                } catch (Exception e7) {
                }
                DlnaClient.this.socket = null;
                try {
                    WifiManager.MulticastLock multicastLock2 = DlnaClient.this.getMulticastLock();
                    if (multicastLock2 != null) {
                        multicastLock2.release();
                    }
                } catch (Exception e8) {
                }
                onDone.invoke();
            }
        });
    }

    public final Pair<Long, Long> getPosition(DlnaDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        String str = serviceType;
        String strSoapRaw = soapRaw(device, str, "GetPositionInfo", "<u:GetPositionInfo xmlns:u=\"" + str + "\"><InstanceID>0</InstanceID></u:GetPositionInfo>");
        if (strSoapRaw == null) {
            return null;
        }
        Long lRegexTime = regexTime(strSoapRaw, "TrackDuration");
        Long lRegexTime2 = regexTime(strSoapRaw, "RelTime");
        if (lRegexTime == null && lRegexTime2 == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(lRegexTime2 != null ? lRegexTime2.longValue() : 0L), Long.valueOf(lRegexTime != null ? lRegexTime.longValue() : 0L));
    }

    public final Integer getVolume(DlnaDevice device) {
        MatchResult matchResultFind$default;
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(device, "device");
        if (StringsKt.isBlank(device.getRcControlUrl())) {
            return null;
        }
        String rcServiceType = device.getRcServiceType();
        if (StringsKt.isBlank(rcServiceType)) {
            rcServiceType = "urn:schemas-upnp-org:service:RenderingControl:1";
        }
        String str2 = rcServiceType;
        String strSoapRawUrl = soapRawUrl(device.getRcControlUrl(), str2, "GetVolume", "<u:GetVolume xmlns:u=\"" + str2 + "\"><InstanceID>0</InstanceID><Channel>Master</Channel></u:GetVolume>");
        if (strSoapRawUrl == null || (matchResultFind$default = Regex.find$default(new Regex("<CurrentVolume>(\\d+)</CurrentVolume>"), strSoapRawUrl, 0, 2, null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(str);
    }

    public final boolean pause(DlnaDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        return soap(device, "Pause", "<u:Pause xmlns:u=\"" + serviceType + "\"><InstanceID>0</InstanceID></u:Pause>");
    }

    public final boolean play(DlnaDevice device, float speed) {
        Intrinsics.checkNotNullParameter(device, "device");
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        return soap(device, "Play", "<u:Play xmlns:u=\"" + serviceType + "\"><InstanceID>0</InstanceID><Speed>" + (((speed % 1.0f) > 0.0f ? 1 : ((speed % 1.0f) == 0.0f ? 0 : -1)) == 0 ? String.valueOf((int) speed) : String.valueOf(speed)) + "</Speed></u:Play>");
    }

    public final boolean seek(DlnaDevice device, long seconds) {
        Intrinsics.checkNotNullParameter(device, "device");
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        return soap(device, "Seek", "<u:Seek xmlns:u=\"" + serviceType + "\"><InstanceID>0</InstanceID><Unit>REL_TIME</Unit><Target>" + fmtHms(seconds) + "</Target></u:Seek>");
    }

    public final boolean setUri(DlnaDevice device, String uri, String metaXml) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(metaXml == null ? "" : metaXml, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        return soap(device, "SetAVTransportURI", "<u:SetAVTransportURI xmlns:u=\"" + serviceType + "\"><InstanceID>0</InstanceID><CurrentURI>" + uri + "</CurrentURI><CurrentURIMetaData>" + strReplace$default + "</CurrentURIMetaData></u:SetAVTransportURI>");
    }

    public final boolean setVolume(DlnaDevice device, int volume) {
        Intrinsics.checkNotNullParameter(device, "device");
        if (StringsKt.isBlank(device.getRcControlUrl())) {
            return false;
        }
        String rcServiceType = device.getRcServiceType();
        if (StringsKt.isBlank(rcServiceType)) {
            rcServiceType = "urn:schemas-upnp-org:service:RenderingControl:1";
        }
        String str = rcServiceType;
        return soapRawUrl(device.getRcControlUrl(), str, "SetVolume", new StringBuilder().append("<u:SetVolume xmlns:u=\"").append(str).append("\"><InstanceID>0</InstanceID><Channel>Master</Channel><DesiredVolume>").append(volume).append("</DesiredVolume></u:SetVolume>").toString()) != null;
    }

    public final boolean stop(DlnaDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        String serviceType = device.getServiceType();
        if (StringsKt.isBlank(serviceType)) {
            serviceType = "urn:schemas-upnp-org:service:AVTransport:1";
        }
        return soap(device, "Stop", "<u:Stop xmlns:u=\"" + serviceType + "\"><InstanceID>0</InstanceID></u:Stop>");
    }
}
