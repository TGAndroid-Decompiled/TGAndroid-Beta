package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class xze implements qhe {
    public final byte a;
    public final Object b;
    public final Object c;

    public xze(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yze yzeVar = (yze) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                yzeVar.d.setLoading(false);
                if (str != null) {
                    x51.b0(yzeVar).f0(str, false);
                    return;
                }
                yzeVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                f0f f0fVar = (f0f) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    x51.b0(f0fVar).f0(str2, false);
                    return;
                }
                f0fVar.finishFragment();
                if (eVar instanceof pxe) {
                    an.i3(new k99(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                k1f k1fVar = (k1f) obj3;
                String str3 = (String) obj;
                k1fVar.getClass();
                ((qhe) obj2).a(str3);
                if (str3 == null && !k1fVar.r) {
                    if (k1fVar.getParentLayout() != null) {
                        for (e eVar2 : k1fVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof pxe) {
                                ((pxe) eVar2).h1();
                            }
                        }
                    }
                    k1fVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((a2f) obj3).l0((TL_wallet.tonConnectSession) obj2, (qhe) obj);
                return;
            case 4:
                q4f q4fVar = (q4f) obj3;
                h31 h31Var = (h31) obj;
                ((qs5[]) obj2)[0].finishFragment();
                uu uuVar = q4fVar.f;
                if (uuVar != null) {
                    q4fVar.finishFragment();
                    uuVar.a(h31Var);
                    return;
                }
                g31.u(q4fVar.getParentActivity(), h31Var.c);
                return;
            default:
                z4f z4fVar = (z4f) obj3;
                z4fVar.getClass();
                an.h3(new yle(z4fVar, (y4f) obj2, (Bitmap) obj, (byte) 23));
                return;
        }
    }
}
