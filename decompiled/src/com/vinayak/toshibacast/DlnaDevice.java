package com.vinayak.toshibacast;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DlnaClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003Je\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006'"}, d2 = {"Lcom/vinayak/toshibacast/DlnaDevice;", "", "name", "", "model", "baseUrl", "controlUrl", "eventUrl", "ip", "serviceType", "rcControlUrl", "rcServiceType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getControlUrl", "getEventUrl", "getIp", "getModel", "getName", "getRcControlUrl", "getRcServiceType", "getServiceType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final /* data */ class DlnaDevice {
    private final String baseUrl;
    private final String controlUrl;
    private final String eventUrl;
    private final String ip;
    private final String model;
    private final String name;
    private final String rcControlUrl;
    private final String rcServiceType;
    private final String serviceType;

    public DlnaDevice(String name, String model, String baseUrl, String controlUrl, String str, String ip, String serviceType, String rcControlUrl, String rcServiceType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(controlUrl, "controlUrl");
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(rcControlUrl, "rcControlUrl");
        Intrinsics.checkNotNullParameter(rcServiceType, "rcServiceType");
        this.name = name;
        this.model = model;
        this.baseUrl = baseUrl;
        this.controlUrl = controlUrl;
        this.eventUrl = str;
        this.ip = ip;
        this.serviceType = serviceType;
        this.rcControlUrl = rcControlUrl;
        this.rcServiceType = rcServiceType;
    }

    public /* synthetic */ DlnaDevice(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? "urn:schemas-upnp-org:service:AVTransport:1" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "urn:schemas-upnp-org:service:RenderingControl:1" : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getControlUrl() {
        return this.controlUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEventUrl() {
        return this.eventUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIp() {
        return this.ip;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRcControlUrl() {
        return this.rcControlUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRcServiceType() {
        return this.rcServiceType;
    }

    public final DlnaDevice copy(String name, String model, String baseUrl, String controlUrl, String eventUrl, String ip, String serviceType, String rcControlUrl, String rcServiceType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(controlUrl, "controlUrl");
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(rcControlUrl, "rcControlUrl");
        Intrinsics.checkNotNullParameter(rcServiceType, "rcServiceType");
        return new DlnaDevice(name, model, baseUrl, controlUrl, eventUrl, ip, serviceType, rcControlUrl, rcServiceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DlnaDevice)) {
            return false;
        }
        DlnaDevice dlnaDevice = (DlnaDevice) other;
        return Intrinsics.areEqual(this.name, dlnaDevice.name) && Intrinsics.areEqual(this.model, dlnaDevice.model) && Intrinsics.areEqual(this.baseUrl, dlnaDevice.baseUrl) && Intrinsics.areEqual(this.controlUrl, dlnaDevice.controlUrl) && Intrinsics.areEqual(this.eventUrl, dlnaDevice.eventUrl) && Intrinsics.areEqual(this.ip, dlnaDevice.ip) && Intrinsics.areEqual(this.serviceType, dlnaDevice.serviceType) && Intrinsics.areEqual(this.rcControlUrl, dlnaDevice.rcControlUrl) && Intrinsics.areEqual(this.rcServiceType, dlnaDevice.rcServiceType);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getControlUrl() {
        return this.controlUrl;
    }

    public final String getEventUrl() {
        return this.eventUrl;
    }

    public final String getIp() {
        return this.ip;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRcControlUrl() {
        return this.rcControlUrl;
    }

    public final String getRcServiceType() {
        return this.rcServiceType;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        return (((((((((((((((this.name.hashCode() * 31) + this.model.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.controlUrl.hashCode()) * 31) + (this.eventUrl == null ? 0 : this.eventUrl.hashCode())) * 31) + this.ip.hashCode()) * 31) + this.serviceType.hashCode()) * 31) + this.rcControlUrl.hashCode()) * 31) + this.rcServiceType.hashCode();
    }

    public String toString() {
        return "DlnaDevice(name=" + this.name + ", model=" + this.model + ", baseUrl=" + this.baseUrl + ", controlUrl=" + this.controlUrl + ", eventUrl=" + this.eventUrl + ", ip=" + this.ip + ", serviceType=" + this.serviceType + ", rcControlUrl=" + this.rcControlUrl + ", rcServiceType=" + this.rcServiceType + ")";
    }
}
