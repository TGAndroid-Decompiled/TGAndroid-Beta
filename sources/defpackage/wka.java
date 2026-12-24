package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class wka implements ko9, jo9, bqb, gl2, ct7, b06, we, pjd, eyc, y65, y23, hg4, iyc, xj8, hi0, OnSuccessListener, fwb, c9b, CameraController.VideoTakeCallback, x78, ny2 {
    public final byte a;
    public final Object b;

    public wka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        int a;
        lwb lwbVar = (lwb) this.b;
        int i = 0;
        b36 J0 = cn.J0(rqdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lwbVar.w.getLayoutParams();
        if (!lwbVar.c) {
            i = rqdVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (lwbVar.c) {
            a = rqdVar.a.f(2).d;
        } else {
            a = rqdVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        zvb zvbVar = lwbVar.s;
        if (zvbVar != null) {
            zvbVar.requestLayout();
        }
        awb awbVar = lwbVar.w;
        if (awbVar != null) {
            awbVar.requestLayout();
        }
        return rqd.b;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(String str) {
        a2b a2bVar = ((fza) this.b).d;
        a2b.b(a2bVar).q(a2bVar.c1, str, new zya(a2bVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((z06) this.b).c((r93) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        g8b g8bVar = (g8b) this.b;
        canvas.save();
        canvas.translate(g8bVar.a.getX(), g8bVar.a.getY());
        g8bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                dyc dycVar = (dyc) obj;
                if (i == 1) {
                    dycVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    dycVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 15:
                g55 g55Var = (g55) obj;
                if (i == 1) {
                    g55Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    g55Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                ej2 ej2Var = (ej2) obj;
                if (i == 1) {
                    ej2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ej2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean d(int i, View view) {
        return ((xka) this.b).V0(i, view);
    }

    @Override
    public final void e() {
        mxa mxaVar = (mxa) this.b;
        float progress = 1.0f - (mxaVar.d.getProgress() * 0.143f);
        yg0 yg0Var = mxaVar.a;
        yg0Var.setScaleX(progress);
        yg0Var.setScaleY(progress);
        mxaVar.invalidate();
    }

    @Override
    public final void f(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wka.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void g(y8b y8bVar, float f, float f2) {
        wqb wqbVar;
        vqb vqbVar = (vqb) this.b;
        if (!vqbVar.v.y) {
            y8bVar.q = new uqb(vqbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(wqbVar.getHeight(), 2.0d) + Math.pow(wqbVar.getWidth(), 2.0d));
            ArrayList arrayList = vqbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((y8b) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                lma lmaVar = (lma) obj;
                if (lmaVar != null) {
                    lmaVar.c();
                    return;
                }
                return;
            default:
                mpb mpbVar = (mpb) obj;
                if (z) {
                    mpbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final void j(int i, int i2) {
        i6b i6bVar = (i6b) this.b;
        i6bVar.x = i;
        i6bVar.y = i2;
        f6b f6bVar = i6bVar.P;
        if (f6bVar != null) {
            f6bVar.invalidate();
        }
    }

    @Override
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + cn.M(7.0f)) - (cn.M(14.0f) * pow), (rectF.bottom + cn.M(7.0f)) - (cn.M(14.0f) * pow), cn.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void l(long j) {
        ((aeb) this.b).g();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 13:
                ((ygb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            default:
                ajb ajbVar = (ajb) obj3;
                htc htcVar = (htc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = htcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    djb.t1(ajbVar.getContext(), false, 0L, ajbVar.c, (TL_stars.StarsTransaction) htcVar.H, ajbVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                    T.presentFragment(new ied());
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        sub subVar = (sub) this.b;
        svb svbVar = subVar.a;
        nn9 nn9Var = svbVar.S0;
        int i = svbVar.c;
        if (nn9Var != null) {
            nn9Var.g(true);
        }
        if (svbVar.q0()) {
            svbVar.s.d();
        }
        if (svbVar.K1 != null && svbVar.F0 != null) {
            svbVar.U1 = false;
            svbVar.V1 = false;
            lf1 lf1Var = svbVar.G0;
            if (lf1Var != null) {
                lf1Var.g(false);
            }
            if (j <= 800) {
                svbVar.f(false, true);
                svbVar.d0(false);
                svbVar.N0.b(false, true);
                nn9 nn9Var2 = svbVar.S0;
                if (nn9Var2 != null) {
                    nn9Var2.g(true);
                }
                try {
                    svbVar.K1.delete();
                    svbVar.K1 = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            svbVar.i0(false, true);
            bsb o = bsb.o(svbVar.K1, str, j);
            o.J0 = svbVar.z0;
            o.K0 = svbVar.A0;
            o.A();
            svbVar.f(false, true);
            svbVar.d0(false);
            svbVar.N0.b(false, true);
            nn9 nn9Var3 = svbVar.S0;
            if (nn9Var3 != null) {
                nn9Var3.g(true);
            }
            if (svbVar.E0.i()) {
                svbVar.K1 = null;
                o.P = 1.0f;
                if (svbVar.E0.l(o)) {
                    bsb a = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
                    svbVar.O1 = a;
                    ytb.a(i, a);
                    svbVar.P1 = false;
                    int videoWidth = svbVar.F0.getVideoWidth();
                    int videoHeight = svbVar.F0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        bsb bsbVar = svbVar.O1;
                        bsbVar.k0 = videoWidth;
                        bsbVar.l0 = videoHeight;
                        bsbVar.z();
                    }
                }
                svbVar.m0(true);
                return;
            }
            svbVar.O1 = o;
            ytb.a(i, o);
            svbVar.P1 = false;
            int videoWidth2 = svbVar.F0.getVideoWidth();
            int videoHeight2 = svbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                bsb bsbVar2 = svbVar.O1;
                bsbVar2.k0 = videoWidth2;
                bsbVar2.l0 = videoHeight2;
                bsbVar2.z();
            }
            svbVar.K(new qub(subVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 19:
                l91 l91Var = (l91) obj2;
                jyb jybVar = (jyb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jybVar.a.size(); i++) {
                    iyb iybVar = (iyb) jybVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = iybVar.a;
                    obj3.b = iybVar.d;
                    obj3.c = iybVar.e;
                    obj3.d = iybVar.b;
                    obj3.e = iybVar.c;
                    arrayList.add(obj3);
                }
                l91Var.a(arrayList);
                return;
            default:
                bnb bnbVar = (bnb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    tk4.b("objimg: no objects");
                    return;
                }
                int i2 = ((wy5) list.get(0)).c;
                String[] strArr = ojf.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    ojf.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                bnbVar.g0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((wy5) list.get(0)).c);
                sb.append(" ");
                sb.append(bnbVar.g0);
                sb.append(" ");
                dg9.s(((wy5) list.get(0)).a, sb);
                u24.g(bnbVar.g0);
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        fi7 fi7Var;
        vj9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                d2b d2bVar = (d2b) obj;
                ImageReceiver imageReceiver2 = d2bVar.d;
                ImageReceiver imageReceiver3 = d2bVar.c;
                if (z && !z2 && (fi7Var = d2bVar.n) != null && fi7Var.C2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && d2bVar.A0 && imageReceiver3.m() != null) {
                    int K0 = cn.K0(imageReceiver3.m());
                    d2bVar.a = K0;
                    CheckBoxBase checkBoxBase = d2bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = l8c.s(K0, l8c.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                mnb mnbVar = (mnb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    mnbVar.q(x);
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        View view = ((oeb) this.b).b;
        if (view instanceof fo1) {
            ((fo1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((e4b) obj).getMessagesController().O3(1);
                return;
            case 22:
                kob kobVar = (kob) obj;
                kobVar.e.presentFragment(new StickersActivity(kobVar.d ? 1 : 0, null));
                efVar.dismiss();
                return;
            default:
                cn.x1((lob) obj);
                efVar.dismiss();
                return;
        }
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void q(ImageReceiver imageReceiver) {
    }

    private final void n(int i, Drawable drawable) {
    }

    private final void o(int i, Drawable drawable) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
