package com.vinayak.toshibacast;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DeviceAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/vinayak/toshibacast/DeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/vinayak/toshibacast/DeviceAdapter$VH;", "onCast", "Lkotlin/Function1;", "Lcom/vinayak/toshibacast/DlnaDevice;", "", "(Lkotlin/jvm/functions/Function1;)V", "devices", "", "selectedIp", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setSelected", "ip", "submit", "list", "", "VH", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class DeviceAdapter extends RecyclerView.Adapter<VH> {
    private final List<DlnaDevice> devices;
    private final Function1<DlnaDevice, Unit> onCast;
    private String selectedIp;

    /* JADX INFO: compiled from: DeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/vinayak/toshibacast/DeviceAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "(Landroid/view/View;)V", "cast", "Lcom/google/android/material/button/MaterialButton;", "getCast", "()Lcom/google/android/material/button/MaterialButton;", "model", "Landroid/widget/TextView;", "getModel", "()Landroid/widget/TextView;", "name", "getName", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class VH extends RecyclerView.ViewHolder {
        private final MaterialButton cast;
        private final TextView model;
        private final TextView name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VH(View v) {
            super(v);
            Intrinsics.checkNotNullParameter(v, "v");
            View viewFindViewById = v.findViewById(R.id.devName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.name = (TextView) viewFindViewById;
            View viewFindViewById2 = v.findViewById(R.id.devModel);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.model = (TextView) viewFindViewById2;
            View viewFindViewById3 = v.findViewById(R.id.btnCast);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.cast = (MaterialButton) viewFindViewById3;
        }

        public final MaterialButton getCast() {
            return this.cast;
        }

        public final TextView getModel() {
            return this.model;
        }

        public final TextView getName() {
            return this.name;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceAdapter(Function1<? super DlnaDevice, Unit> onCast) {
        Intrinsics.checkNotNullParameter(onCast, "onCast");
        this.onCast = onCast;
        this.devices = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(DeviceAdapter this$0, DlnaDevice d, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(d, "$d");
        this$0.onCast.invoke(d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.devices.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final DlnaDevice dlnaDevice = this.devices.get(position);
        holder.getName().setText(dlnaDevice.getName());
        holder.getModel().setText(StringsKt.isBlank(dlnaDevice.getModel()) ^ true ? dlnaDevice.getModel() : dlnaDevice.getIp());
        if (this.selectedIp != null && Intrinsics.areEqual(dlnaDevice.getIp(), this.selectedIp)) {
            holder.getCast().setText("✓ Connected");
            holder.getCast().setEnabled(false);
            holder.getCast().setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.bg_connected));
            holder.getCast().setBackgroundTintList(null);
        } else {
            holder.getCast().setText("Cast");
            holder.getCast().setEnabled(true);
            holder.getCast().setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.bg_gradient_primary));
            holder.getCast().setBackgroundTintList(null);
        }
        holder.getCast().setOnClickListener(new View.OnClickListener() { // from class: com.vinayak.toshibacast.DeviceAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceAdapter.onBindViewHolder$lambda$0(this.f$0, dlnaDevice, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_device, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new VH(viewInflate);
    }

    public final void setSelected(String ip) {
        this.selectedIp = ip;
        notifyDataSetChanged();
    }

    public final void submit(List<DlnaDevice> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.devices.clear();
        this.devices.addAll(list);
        notifyDataSetChanged();
    }
}
