package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yp5 implements q12 {
    public final cq5 a;

    public yp5(cq5 cq5Var) {
        this.a = cq5Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        cq5 cq5Var = this.a;
        e eVar = cq5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (s12Var = cq5Var.c) != null) {
            if (i != 8 && i != 7) {
                s12Var.I(i);
                if (i == 0) {
                    cq5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = cq5Var.c.d2.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof uq6) {
                    uq6 uq6Var = (uq6) obj;
                    String str2 = uq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = uq6Var.I;
                    }
                    obj2.e = uq6Var.c;
                    obj2.f = uq6Var.g;
                    obj2.k = uq6Var.s;
                    obj2.p = uq6Var.d();
                    obj2.o = uq6Var.b;
                    obj2.z = uq6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = uq6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = uq6Var.n;
                    obj2.j = uq6Var.r;
                    obj2.h = uq6Var.x;
                    TLRPC.VideoSize videoSize = uq6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof yq6) {
                    yq6 yq6Var = (yq6) obj;
                    String str3 = yq6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = yq6Var;
                    }
                    obj2.e = yq6Var.c;
                    obj2.f = yq6Var.g;
                    obj2.k = yq6Var.s;
                    CharSequence charSequence2 = yq6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = yq6Var.n;
                    obj2.j = yq6Var.r;
                    obj2.h = yq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                    if (botInlineResult != null && yq6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = yq6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            cq5Var.e(arrayList, z5);
            if (i != 8) {
                cq5Var.c.a(true);
            }
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final void f0() {
        this.a.q();
    }

    @Override
    public final void m0() {
        hl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
