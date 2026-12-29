package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
public final class w6a implements um3, t18, rk9, sg9, rg9, egb, li2, an7, fu5, re, cxf, obf, s25, xz2, lc4, sbf, gd8, lh0, OnSuccessListener, fmb, oza, CameraController.VideoTakeCallback {
    public final byte a;
    public final Object b;

    public w6a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        dc7 dc7Var;
        ic9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                qsa qsaVar = (qsa) obj;
                ImageReceiver imageReceiver2 = qsaVar.d;
                ImageReceiver imageReceiver3 = qsaVar.c;
                if (z && !z2 && (dc7Var = qsaVar.n) != null && dc7Var.E2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.E(imageReceiver3.m(), false));
                }
                if (z && !z2 && qsaVar.A0 && imageReceiver3.m() != null) {
                    int K0 = nm.K0(imageReceiver3.m());
                    qsaVar.a = K0;
                    CheckBoxBase checkBoxBase = qsaVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = yle.s(K0, yle.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                qdb qdbVar = (qdb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    qdbVar.q(x);
                    return;
                }
                return;
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        View view = ((x4b) this.b).b;
        if (view instanceof pm1) {
            ((pm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void a(String str) {
        nsa nsaVar = (nsa) ((zzf) this.b).e;
        nsa.b(nsaVar).q(nsaVar.c1, str, new aqa(nsaVar, (byte) 1));
    }

    @Override
    public final void b(Canvas canvas) {
        sya syaVar = (sya) this.b;
        canvas.save();
        canvas.translate(syaVar.a.getX(), syaVar.a.getY());
        syaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                vda vdaVar = (vda) obj;
                if (vdaVar != null) {
                    vdaVar.c();
                    return;
                }
                return;
            default:
                pfb pfbVar = (pfb) obj;
                if (z) {
                    pfbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                b15 b15Var = (b15) obj;
                if (i == 1) {
                    b15Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    b15Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                kg2 kg2Var = (kg2) obj;
                if (i == 1) {
                    kg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    kg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void e(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6a.e(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean f(int i, View view) {
        return ((gca) this.b).V0(i, view);
    }

    @Override
    public final void g() {
        qoa qoaVar = (qoa) this.b;
        float progress = 1.0f - (qoaVar.d.getProgress() * 0.143f);
        cg0 cg0Var = qoaVar.a;
        cg0Var.setScaleX(progress);
        cg0Var.setScaleY(progress);
        qoaVar.invalidate();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((tb) this.b).a((Integer) obj);
    }

    @Override
    public final void i(kza kzaVar, float f, float f2) {
        ygb ygbVar;
        xgb xgbVar = (xgb) this.b;
        if (!xgbVar.v.y) {
            kzaVar.q = new wgb(xgbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(ygbVar.getHeight(), 2.0d) + Math.pow(ygbVar.getWidth(), 2.0d));
            ArrayList arrayList = xgbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((kza) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                ((h7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            default:
                i9b i9bVar = (i9b) obj3;
                v6f v6fVar = (v6f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = v6fVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    l9b.t1(i9bVar.getContext(), false, 0L, i9bVar.c, (TL_stars.StarsTransaction) v6fVar.H, i9bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                    T.presentFragment(new wrf());
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void k(int i, int i2) {
        uwa uwaVar = (uwa) this.b;
        uwaVar.x = i;
        uwaVar.y = i2;
        rwa rwaVar = uwaVar.P;
        if (rwaVar != null) {
            rwaVar.invalidate();
        }
    }

    @Override
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + nm.M(7.0f)) - (nm.M(14.0f) * pow), (rectF.bottom + nm.M(7.0f)) - (nm.M(14.0f) * pow), nm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void m(long j) {
        ((j4b) this.b).g();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        skb skbVar = (skb) this.b;
        rlb rlbVar = skbVar.a;
        vf9 vf9Var = rlbVar.S0;
        int i = rlbVar.c;
        if (vf9Var != null) {
            vf9Var.g(true);
        }
        if (rlbVar.q0()) {
            rlbVar.s.d();
        }
        if (rlbVar.K1 != null && rlbVar.F0 != null) {
            rlbVar.U1 = false;
            rlbVar.V1 = false;
            w89 w89Var = rlbVar.G0;
            if (w89Var != null) {
                w89Var.f(false);
            }
            if (j <= 800) {
                rlbVar.f(false, true);
                rlbVar.d0(false);
                rlbVar.N0.b(false, true);
                vf9 vf9Var2 = rlbVar.S0;
                if (vf9Var2 != null) {
                    vf9Var2.g(true);
                }
                try {
                    rlbVar.K1.delete();
                    rlbVar.K1 = null;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            rlbVar.i0(false, true);
            fib o = fib.o(rlbVar.K1, str, j);
            o.J0 = rlbVar.z0;
            o.K0 = rlbVar.A0;
            o.A();
            rlbVar.f(false, true);
            rlbVar.d0(false);
            rlbVar.N0.b(false, true);
            vf9 vf9Var3 = rlbVar.S0;
            if (vf9Var3 != null) {
                vf9Var3.g(true);
            }
            if (rlbVar.E0.i()) {
                rlbVar.K1 = null;
                o.P = 1.0f;
                if (rlbVar.E0.l(o)) {
                    fib a = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
                    rlbVar.O1 = a;
                    gb1.a(i, a);
                    rlbVar.P1 = false;
                    int videoWidth = rlbVar.F0.getVideoWidth();
                    int videoHeight = rlbVar.F0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        fib fibVar = rlbVar.O1;
                        fibVar.k0 = videoWidth;
                        fibVar.l0 = videoHeight;
                        fibVar.z();
                    }
                }
                rlbVar.m0(true);
                return;
            }
            rlbVar.O1 = o;
            gb1.a(i, o);
            rlbVar.P1 = false;
            int videoWidth2 = rlbVar.F0.getVideoWidth();
            int videoHeight2 = rlbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                fib fibVar2 = rlbVar.O1;
                fibVar2.k0 = videoWidth2;
                fibVar2.l0 = videoHeight2;
                fibVar2.z();
            }
            rlbVar.K(new qkb(skbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                b81 b81Var = (b81) obj2;
                pob pobVar = (pob) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < pobVar.a.size(); i++) {
                    oob oobVar = (oob) pobVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = oobVar.a;
                    obj3.b = oobVar.d;
                    obj3.c = oobVar.e;
                    obj3.d = oobVar.b;
                    obj3.e = oobVar.c;
                    arrayList.add(obj3);
                }
                b81Var.a(arrayList);
                return;
            default:
                fdb fdbVar = (fdb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ug4.b("objimg: no objects");
                    return;
                }
                int i2 = ((at5) list.get(0)).c;
                String[] strArr = ixh.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    ixh.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                fdbVar.g0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((at5) list.get(0)).c);
                sb.append(" ");
                sb.append(fdbVar.g0);
                sb.append(" ");
                y69.r(((at5) list.get(0)).a, sb);
                oz3.g(fdbVar.g0);
                return;
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(long j, r88 r88Var) {
        cyg.a(j, r88Var, ((r9a) this.b).c);
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        im3 im3Var = (im3) this.b;
        int i3 = im3Var.N0;
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = im3Var.F0;
        for (ol4 ol4Var : hashMap.keySet()) {
            arrayList2.add((dc7) hashMap.get(ol4Var));
        }
        hashMap.clear();
        im3Var.R(false);
        boolean z3 = true;
        if (arrayList.size() <= 1 && ((bn7) arrayList.get(0)).a != t9f.h(j5.a(i3).a).e() && charSequence == null) {
            long j = ((bn7) arrayList.get(0)).a;
            Bundle m = eu2.m("scrollToTopOnResume", true);
            if (gj3.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (gj3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!mk7.w1(j5.a(i3).a).C(m, an3Var, null, null)) {
                    return true;
                }
            }
            yv1 yv1Var = new yv1(m);
            an3Var.presentFragment(yv1Var, true);
            yv1Var.tc(arrayList2);
            return true;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            long j2 = ((bn7) arrayList.get(i4)).a;
            if (charSequence != null) {
                oha.B(j5.a(i3).a).q0(mha.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            oha.B(j5.a(i3).a).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i4++;
            z3 = z3;
        }
        boolean z4 = z3;
        an3Var.finishFragment();
        return z4;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((rua) obj).getMessagesController().O3(1);
                return;
            case 24:
                neb nebVar = (neb) obj;
                nebVar.e.presentFragment(new StickersActivity(nebVar.d ? 1 : 0, null));
                zeVar.dismiss();
                return;
            default:
                nm.x1((oeb) obj);
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        ((p8a) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return b4g.b;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    private final void q(ImageReceiver imageReceiver) {
    }

    private final void v(ImageReceiver imageReceiver) {
    }

    private final void n(int i, Drawable drawable) {
    }

    private final void o(int i, Drawable drawable) {
    }

    @Override
    public final void V(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
