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
public final class w82 extends f92 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public w82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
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
        v82 v82Var = this.c.T;
        int childCount = v82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = v82Var.getChildAt(i);
            if (childAt instanceof yn8) {
                yn8 yn8Var = (yn8) childAt;
                yn8Var.a.getImageReceiver().u0(true, true);
                yn8Var.k(true);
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
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        y42 y42Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (!arrayList.isEmpty() && !y42Var.Z0) {
            if (bzcVar != null && i >= 0 && i < arrayList.size()) {
                ((l17) arrayList.get(i)).s = bzcVar;
            }
            e eVar = y42Var.n1;
            if (!(eVar instanceof wx1) || !((wx1) eVar).B()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    l17 l17Var = (l17) ChatAttachAlertPhotoLayout.U1.get(i4);
                    if (l17Var.x <= 0) {
                        cn.e(l17Var.I);
                    }
                }
            }
            y42Var.C();
            PhotoViewer.r0();
            PhotoViewer.r0().S = false;
            PhotoViewer.r0().y2 = false;
            el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new q82(this, z2, z, i2));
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
    public final vz5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            y42 y42Var = chatAttachAlertPhotoLayout.d;
            y42Var.g3.I0(0, true, true, 0, 0, 0L, y42Var.w0(), false, 0L);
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
            cn.h3(new xq1(this, (byte) 27), 1000L);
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
                    l17 l17Var = (l17) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(l17Var.I).delete();
                    if (l17Var.h != null) {
                        new File(l17Var.h).delete();
                    }
                    if (l17Var.c != null) {
                        new File(l17Var.c).delete();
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
        y42 y42Var = this.c.d;
        if (!y42Var.J0 && !y42Var.L0) {
            return true;
        }
        return false;
    }
}
