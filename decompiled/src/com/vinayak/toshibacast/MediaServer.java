package com.vinayak.toshibacast;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0006J\u0006\u0010\u001e\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010 \u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/vinayak/toshibacast/MediaServer;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentMime", "", "currentPath", "currentSize", "", "currentUri", "Landroid/net/Uri;", "running", "", "serverSocket", "Ljava/net/ServerSocket;", "thread", "Ljava/lang/Thread;", "acceptLoop", "", "handleClient", "client", "Ljava/net/Socket;", "localIp", "port", "", "serve", "uri", "size", "mime", "start", "stop", "streamPath", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class MediaServer {
    private final Context context;
    private String currentMime;
    private String currentPath;
    private long currentSize;
    private Uri currentUri;
    private boolean running;
    private ServerSocket serverSocket;
    private Thread thread;

    public MediaServer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.currentMime = "application/octet-stream";
        this.currentPath = "stream";
    }

    private final void acceptLoop() {
        while (this.running) {
            try {
                ServerSocket serverSocket = this.serverSocket;
                Socket socketAccept = serverSocket != null ? serverSocket.accept() : null;
                if (socketAccept == null) {
                    return;
                } else {
                    handleClient(socketAccept);
                }
            } catch (Exception e) {
                if (!this.running) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0302  */
    /* JADX WARN: Code duplicated, block: B:106:0x0312  */
    /* JADX WARN: Code duplicated, block: B:110:0x031e A[LOOP:1: B:104:0x030e->B:110:0x031e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0335 A[Catch: all -> 0x0323, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0323, blocks: (B:107:0x0316, B:117:0x0335), top: B:177:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x034f  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:128:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:135:0x03be  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:210:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x02fd A[Catch: Exception -> 0x0450, TryCatch #0 {Exception -> 0x0450, blocks: (B:3:0x000c, B:5:0x0025, B:7:0x0030, B:10:0x0038, B:12:0x0050, B:14:0x0054, B:15:0x0067, B:36:0x0113, B:39:0x0163, B:41:0x017c, B:43:0x0185, B:48:0x0191, B:166:0x0419, B:53:0x01ac, B:55:0x01b0, B:57:0x01b8, B:59:0x01cb, B:61:0x01d3, B:63:0x01e5, B:69:0x0202, B:71:0x0208, B:73:0x021f, B:75:0x023f, B:77:0x0247, B:79:0x0255, B:82:0x0260, B:84:0x0266, B:86:0x026d, B:88:0x0277, B:91:0x0280, B:99:0x02fd, B:101:0x0304, B:150:0x03e7, B:163:0x0409, B:164:0x040c, B:18:0x0072, B:20:0x0080, B:24:0x008f, B:25:0x00a5, B:27:0x00ae, B:28:0x00c6, B:30:0x00cf, B:31:0x00e7, B:33:0x00f0, B:6:0x0028, B:160:0x0406), top: B:174:0x000c, inners: #3 }] */
    private final void handleClient(Socket client) {
        String str;
        long j;
        String str2;
        Object obj;
        long j2;
        long j3;
        Throwable th;
        InputStream inputStream;
        long j4;
        OutputStream outputStream;
        String str3;
        byte[] bArr;
        Object obj2;
        long j5;
        int i;
        int i2;
        long j6;
        long jSkip;
        try {
            client.setSoTimeout(30000);
            InputStream inputStream2 = client.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream2, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) line, new String[]{" "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 2) {
                client.close();
                return;
            }
            String str4 = (String) listSplit$default.get(0);
            String str5 = (String) listSplit$default.get(1);
            String string = null;
            String string2 = "";
            String string3 = "";
            String string4 = "";
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 == null || StringsKt.isBlank(line2)) {
                    break;
                    break;
                }
                bufferedReader = bufferedReader;
                if (StringsKt.startsWith(line2, "Range:", true)) {
                    string = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line2, ":", (String) null, 2, (Object) null)).toString();
                } else if (StringsKt.startsWith(line2, "User-Agent:", true)) {
                    string2 = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line2, ":", (String) null, 2, (Object) null)).toString();
                } else if (StringsKt.startsWith(line2, "transferMode.dlna.org:", true)) {
                    string3 = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line2, ":", (String) null, 2, (Object) null)).toString();
                } else if (StringsKt.startsWith(line2, "getcontentFeatures.dlna.org:", true)) {
                    string4 = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line2, ":", (String) null, 2, (Object) null)).toString();
                }
            }
            DlnaClient.Log.INSTANCE.d("HTTP " + str4 + " " + str5 + " UA='" + string2 + "' range=" + string + " transfer=" + string3 + " features=" + string4);
            boolean z = Intrinsics.areEqual(str5, "/stream") || Intrinsics.areEqual(str5, new StringBuilder().append("/").append(this.currentPath).toString()) || (StringsKt.startsWith$default(str5, "/stream", false, 2, (Object) null) && str5.length() <= 12);
            if (!Intrinsics.areEqual(str4, "GET") || !z) {
                OutputStream outputStream2 = client.getOutputStream();
                byte[] bytes = ("HTTP/1.1 404 Not Found\r\nContent-Length: " + "Not Found".length() + "\r\n\r\nNot Found").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream2.write(bytes);
                client.close();
                return;
            }
            Uri uri = this.currentUri;
            if (uri == null) {
                MediaServer mediaServer = this;
                client.close();
                return;
            }
            ContentResolver contentResolver = this.context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                MediaServer mediaServer2 = this;
                client.close();
                return;
            }
            long jLongValue = 0;
            long j7 = this.currentSize > 0 ? this.currentSize - 1 : Long.MAX_VALUE;
            try {
                try {
                    try {
                        if (string != null) {
                            str = "";
                            if (this.currentSize > 0) {
                                j = j7;
                                MatchResult matchResultFind$default = Regex.find$default(new Regex("bytes=(\\d*)-(\\d*)"), string, 0, 2, null);
                                if (matchResultFind$default != null) {
                                    Long longOrNull = StringsKt.toLongOrNull(matchResultFind$default.getGroupValues().get(1));
                                    Long longOrNull2 = StringsKt.toLongOrNull(matchResultFind$default.getGroupValues().get(2));
                                    jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
                                    long jLongValue2 = (longOrNull2 == null || longOrNull2.longValue() >= this.currentSize) ? j : longOrNull2.longValue();
                                    long j8 = jLongValue >= this.currentSize ? this.currentSize - 1 : jLongValue;
                                    if (jLongValue2 >= this.currentSize) {
                                        jLongValue2 = this.currentSize - 1;
                                    }
                                    if (j8 <= jLongValue2) {
                                        String str6 = "Content-Range: bytes " + j8 + "-" + jLongValue2 + "/" + this.currentSize + "\r\n";
                                        long j9 = jLongValue2;
                                        obj = "206 Partial Content";
                                        jLongValue = j8;
                                        str2 = str6;
                                        j2 = j9;
                                    } else {
                                        jLongValue = j8;
                                        j2 = jLongValue2;
                                        str2 = "";
                                        obj = "200 OK";
                                    }
                                }
                                if (j2 < Long.MAX_VALUE) {
                                    j3 = (j2 - jLongValue) + 1;
                                } else {
                                    j3 = -1;
                                }
                                InputStream inputStream3 = inputStreamOpenInputStream;
                                inputStream = inputStream3;
                                j4 = 0;
                                while (j4 < jLongValue) {
                                    j6 = j2;
                                    try {
                                        jSkip = inputStream.skip(jLongValue - j4);
                                        if (jSkip > 0) {
                                            break;
                                        }
                                        j4 += jSkip;
                                        j2 = j6;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            CloseableKt.closeFinally(inputStream3, th);
                                            throw th3;
                                        }
                                    }
                                }
                                break;
                                outputStream = client.getOutputStream();
                                if (j3 >= 0) {
                                    str3 = "Content-Length: " + j3 + "\r\n";
                                } else {
                                    str3 = str;
                                }
                                byte[] bytes2 = ("HTTP/1.1 " + obj + "\r\nContent-Type: " + this.currentMime + "\r\nAccept-Ranges: bytes\r\ntransferMode.dlna.org: Streaming\r\ncontentFeatures.dlna.org: DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000\r\n" + ((Object) str2) + str3 + "Connection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                outputStream.write(bytes2);
                                bArr = new byte[65536];
                                obj2 = obj;
                                j5 = j3;
                                while (true) {
                                    try {
                                        i = inputStream.read(bArr);
                                        if (i <= 0) {
                                            break;
                                        }
                                        if (j5 > 0) {
                                            obj2 = obj2;
                                            if (i > j5) {
                                                try {
                                                    outputStream.write(bArr, 0, (int) j5);
                                                    break;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    throw th;
                                                }
                                            }
                                            i2 = 0;
                                        } else {
                                            i2 = 0;
                                            obj2 = obj2;
                                        }
                                        try {
                                            outputStream.write(bArr, i2, i);
                                            if (j5 > 0) {
                                                j5 -= (long) i;
                                                if (j5 > 0) {
                                                    break;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                }
                                outputStream.flush();
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream3, null);
                                client.close();
                                return;
                            }
                            j = j7;
                        } else {
                            str = "";
                            j = j7;
                        }
                        outputStream.flush();
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream3, null);
                        client.close();
                        return;
                    } catch (Throwable th7) {
                        th = th7;
                        throw th;
                    }
                    outputStream = client.getOutputStream();
                    if (j3 >= 0) {
                        str3 = "Content-Length: " + j3 + "\r\n";
                    } else {
                        str3 = str;
                    }
                    byte[] bytes3 = ("HTTP/1.1 " + obj + "\r\nContent-Type: " + this.currentMime + "\r\nAccept-Ranges: bytes\r\ntransferMode.dlna.org: Streaming\r\ncontentFeatures.dlna.org: DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000\r\n" + ((Object) str2) + str3 + "Connection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    outputStream.write(bytes3);
                    bArr = new byte[65536];
                    obj2 = obj;
                    j5 = j3;
                    while (true) {
                        i = inputStream.read(bArr);
                        if (i <= 0) {
                            break;
                            break;
                        }
                        if (j5 > 0) {
                            obj2 = obj2;
                            if (i > j5) {
                                outputStream.write(bArr, 0, (int) j5);
                                break;
                                break;
                            }
                            i2 = 0;
                        } else {
                            i2 = 0;
                            obj2 = obj2;
                        }
                        outputStream.write(bArr, i2, i);
                        if (j5 > 0) {
                            j5 -= (long) i;
                            if (j5 > 0) {
                                break;
                            }
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
                inputStream = inputStream3;
                j4 = 0;
                while (j4 < jLongValue) {
                    j6 = j2;
                    jSkip = inputStream.skip(jLongValue - j4);
                    if (jSkip > 0) {
                        break;
                    }
                    j4 += jSkip;
                    j2 = j6;
                }
                break;
            } catch (Throwable th9) {
                th = th9;
            }
            str2 = "";
            obj = "200 OK";
            j2 = j;
            if (j2 < Long.MAX_VALUE) {
                j3 = (j2 - jLongValue) + 1;
            } else {
                j3 = -1;
            }
            InputStream inputStream4 = inputStreamOpenInputStream;
        } catch (Exception e) {
            try {
                client.close();
            } catch (Exception e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(MediaServer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.acceptLoop();
    }

    public final String localIp() {
        Enumeration<InetAddress> inetAddresses;
        String hostAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return null;
            }
            String str = null;
            Iterator it = CollectionsKt.iterator(networkInterfaces);
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                String name = networkInterface.getName();
                if (name == null) {
                    name = "";
                }
                if (networkInterface.isUp() && !networkInterface.isLoopback() && (inetAddresses = networkInterface.getInetAddresses()) != null) {
                    String str2 = null;
                    Iterator it2 = CollectionsKt.iterator(inetAddresses);
                    while (it2.hasNext()) {
                        InetAddress inetAddress = (InetAddress) it2.next();
                        if (!inetAddress.isLoopbackAddress() && (hostAddress = inetAddress.getHostAddress()) != null && StringsKt.contains$default((CharSequence) hostAddress, (CharSequence) ".", false, 2, (Object) null) && !StringsKt.startsWith$default(hostAddress, "169.254", false, 2, (Object) null)) {
                            str2 = hostAddress;
                            break;
                        }
                    }
                    if (str2 == null) {
                        continue;
                    } else {
                        if (StringsKt.startsWith$default(name, "wlan", false, 2, (Object) null)) {
                            return str2;
                        }
                        if (str == null) {
                            str = str2;
                        }
                    }
                }
            }
            return str;
        } catch (Exception e) {
            return null;
        }
    }

    public final int port() {
        ServerSocket serverSocket = this.serverSocket;
        if (serverSocket != null) {
            return serverSocket.getLocalPort();
        }
        return 0;
    }

    public final void serve(Uri uri, long size, String mime) {
        String str;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.currentUri = uri;
        this.currentSize = size;
        String str2 = mime;
        if (StringsKt.isBlank(str2)) {
            str2 = "application/octet-stream";
        }
        this.currentMime = str2;
        if (StringsKt.startsWith$default(mime, "video", false, 2, (Object) null)) {
            str = "stream.mp4";
        } else if (StringsKt.startsWith$default(mime, "image", false, 2, (Object) null)) {
            str = "stream.jpg";
        } else {
            str = StringsKt.startsWith$default(mime, "audio", false, 2, (Object) null) ? "stream.mp3" : "stream";
        }
        this.currentPath = str;
        if (this.running) {
            return;
        }
        start();
    }

    public final void start() {
        if (this.running) {
            return;
        }
        try {
            this.serverSocket = new ServerSocket(0);
            this.running = true;
            Thread thread = new Thread(new Runnable() { // from class: com.vinayak.toshibacast.MediaServer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MediaServer.start$lambda$0(this.f$0);
                }
            });
            thread.setName("media-server");
            thread.start();
            this.thread = thread;
        } catch (Exception e) {
            DlnaClient.Log.INSTANCE.d("MediaServer start FAIL: " + e);
        }
    }

    public final void stop() {
        this.running = false;
        try {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Exception e) {
        }
        this.serverSocket = null;
    }

    /* JADX INFO: renamed from: streamPath, reason: from getter */
    public final String getCurrentPath() {
        return this.currentPath;
    }
}
