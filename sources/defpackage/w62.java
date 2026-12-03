package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class w62 extends c72 {
    public final ChatAttachAlertPhotoLayout b;

    public w62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t62 t62Var = chatAttachAlertPhotoLayout.Q;
        uy uyVar = chatAttachAlertPhotoLayout.d.b;
        if (uyVar != null) {
            uyVar.setScaleX(1.0f);
            uyVar.setScaleY(1.0f);
        }
        int childCount = t62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t62Var.getChildAt(i);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                dd8Var.getImageView().getImageReceiver().v0(true, true);
                dd8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        pl.f3(new cp1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (x22Var != null && x22Var.h1 != z) {
            x22Var.T0(z, true);
            chatAttachAlertPhotoLayout.s1.a(!x22Var.h1, true);
        }
    }

    @Override
    public final void F() {
        t62 t62Var = this.b.Q;
        int childCount = t62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t62Var.getChildAt(i);
            if (childAt instanceof dd8) {
                ((dd8) childAt).h(true);
            }
        }
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        x22Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        ms6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = pkcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (!x22Var.M(x22Var.j0().getText())) {
            x22Var.B();
            if (PhotoViewer.r0().v7) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                if (!hashMap.isEmpty()) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        Object obj = hashMap.get(arrayList.get(i4));
                        if (obj instanceof ms6) {
                            ms6 ms6Var = (ms6) obj;
                            if (i4 == 0) {
                                CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                                ms6Var.n = iw6.d0(ygc.t0).Y(charSequenceArr, false, true);
                                CharSequence charSequence = charSequenceArr[0];
                                ms6Var.a = charSequence;
                                if (x22Var.M(charSequence)) {
                                    return;
                                }
                            } else {
                                ms6Var.a = null;
                            }
                        }
                    }
                }
            }
            if (x22Var != null) {
                x22Var.M2 = false;
            }
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new o62(this, z, i2, z2));
        }
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wg0 wg0Var;
        ii8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (wg0Var = x22Var.a2) != null && (closeIntoObject = ((tr5) wg0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            int[] iArr = new int[2];
            s0.getImageView().getLocationInWindow(iArr);
            ii8 ii8Var = new ii8();
            ii8Var.b = iArr[0];
            ii8Var.c = iArr[1];
            ii8Var.d = chatAttachAlertPhotoLayout.Q;
            ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
            ii8Var.a = imageReceiver;
            ii8Var.e = imageReceiver.p();
            ii8Var.k = s0.getScale();
            ii8Var.i = (int) x22Var.i0();
            s0.h(false);
            return ii8Var;
        }
        return null;
    }

    @Override
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        dd8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            ms6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, wtb.R4);
                } else if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, wtb.R4);
                } else if (t0.I != null) {
                    s0.getImageView().s(t0.J, t0.K, true);
                    if (t0.b) {
                        bf0 imageView = s0.getImageView();
                        StringBuilder l = ep9.l(i2, "vthumb://", ":");
                        l.append(t0.I);
                        imageView.p(l.toString(), null, wtb.R4);
                        return;
                    }
                    bf0 imageView2 = s0.getImageView();
                    StringBuilder l2 = ep9.l(i2, "thumb://", ":");
                    l2.append(t0.I);
                    imageView2.p(l2.toString(), null, wtb.R4);
                } else {
                    s0.getImageView().setImageDrawable(wtb.R4);
                }
            }
        }
    }

    @Override
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof cw1) {
            return ((cw1) eVar).a();
        }
        return 0L;
    }

    @Override
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = this.b.s0(i);
        if (s0 != null) {
            s0.h(true);
        }
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.D0();
        chatAttachAlertPhotoLayout.I0(-1, true);
    }

    @Override
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        SpannableStringBuilder spannableStringBuilder;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    charSequence2 = ms6Var.a;
                    arrayList = ms6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    charSequence2 = qs6Var.I;
                    arrayList = qs6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    if (!(charSequence2 instanceof Spannable)) {
                        spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                    } else {
                        spannableStringBuilder = charSequence2;
                    }
                    u87.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(pm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final hr5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        dd8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override
    public final boolean l() {
        x22 x22Var = this.b.d;
        if (x22Var != null && (x22Var.k1 instanceof cw1)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean p() {
        x22 x22Var = this.b.d;
        if (x22Var != null && x22Var.L2 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.b.I0(-1, false);
    }

    @Override
    public final boolean v() {
        u87 u87Var;
        x22 x22Var = this.b.d;
        if (x22Var != null && (u87Var = x22Var.L2) != null && u87Var.q5()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y() {
        x22 x22Var = this.b.d;
        if (!x22Var.G0 && !x22Var.I0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        x22 x22Var = this.b.d;
        if (x22Var != null && x22Var.h1) {
            return true;
        }
        return false;
    }
}
