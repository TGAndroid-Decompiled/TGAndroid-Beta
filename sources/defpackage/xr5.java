package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xr5 implements q22 {
    public final bs5 a;

    public xr5(bs5 bs5Var) {
        this.a = bs5Var;
    }

    @Override
    public final void L() {
        this.a.q();
    }

    @Override
    public final void b0() {
        pl.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        bs5 bs5Var = this.a;
        e eVar = bs5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (w22Var = bs5Var.c) != null) {
            if (i != 8 && i != 7) {
                w22Var.Y(i);
                if (i == 0) {
                    bs5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = bs5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    String str2 = ws6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ws6Var.I;
                    }
                    obj2.e = ws6Var.c;
                    obj2.f = ws6Var.g;
                    obj2.k = ws6Var.s;
                    obj2.p = ws6Var.d();
                    obj2.o = ws6Var.b;
                    obj2.z = ws6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = ws6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ws6Var.n;
                    obj2.j = ws6Var.r;
                    obj2.h = ws6Var.x;
                    TLRPC.VideoSize videoSize = ws6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof at6) {
                    at6 at6Var = (at6) obj;
                    String str3 = at6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = at6Var;
                    }
                    obj2.e = at6Var.c;
                    obj2.f = at6Var.g;
                    obj2.k = at6Var.s;
                    CharSequence charSequence2 = at6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = at6Var.n;
                    obj2.j = at6Var.r;
                    obj2.h = at6Var.x;
                    TLRPC.BotInlineResult botInlineResult = at6Var.N;
                    if (botInlineResult != null && at6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = at6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            bs5Var.e(arrayList, z5);
            if (i != 8) {
                bs5Var.c.W(true);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
