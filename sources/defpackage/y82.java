package defpackage;

import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class y82 extends h92 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public y82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void F() {
        x82 x82Var = this.c.T;
        int childCount = x82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x82Var.getChildAt(i);
            if (childAt instanceof yo8) {
                yo8 yo8Var = (yo8) childAt;
                yo8Var.a.getImageReceiver().u0(true, true);
                yo8Var.k(true);
            }
        }
    }

    @Override
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.Z0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        a52 a52Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (!arrayList.isEmpty() && !a52Var.Z0) {
            if (n0dVar != null && i >= 0 && i < arrayList.size()) {
                ((a27) arrayList.get(i)).s = n0dVar;
            }
            e eVar = a52Var.n1;
            if (!(eVar instanceof yx1) || !((yx1) eVar).B()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    a27 a27Var = (a27) ChatAttachAlertPhotoLayout.U1.get(i4);
                    if (a27Var.x <= 0) {
                        cn.e(a27Var.I);
                    }
                }
            }
            a52Var.C();
            PhotoViewer.r0();
            PhotoViewer.r0().S = false;
            PhotoViewer.r0().y2 = false;
            el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new s82(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override
    public final boolean h() {
        if (this.c.d.Z2 != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final zz5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            a52 a52Var = chatAttachAlertPhotoLayout.d;
            a52Var.g3.J0(0, true, true, 0, 0, 0L, a52Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.q0) {
            chatAttachAlertPhotoLayout.G0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.N.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.a1(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            cn.h3(new zq1(this, (byte) 26), 1000L);
            chatAttachAlertPhotoLayout.A0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.Q0 = 0.0f;
            chatAttachAlertPhotoLayout.h0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.h0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.I0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    a27 a27Var = (a27) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(a27Var.I).delete();
                    if (a27Var.h != null) {
                        new File(a27Var.h).delete();
                    }
                    if (a27Var.c != null) {
                        new File(a27Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.E0.setVisibility(4);
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override
    public final boolean y() {
        a52 a52Var = this.c.d;
        if (!a52Var.J0 && !a52Var.L0) {
            return true;
        }
        return false;
    }
}
