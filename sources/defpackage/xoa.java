package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class xoa implements jr5, d2d, kic, iz4, yz2, ta4, oic, a88, lg0, OnSuccessListener, nd, bib, jva, CameraController.VideoTakeCallback, lw7, lv2, Vector.TLDeserializer, lqa {
    public final byte a;
    public final Object b;

    public xoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        View view = ((s0b) this.b).b;
        if (view instanceof fm1) {
            ((fm1) view).W();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        u87 u87Var;
        l79 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yoa yoaVar = (yoa) obj;
                ImageReceiver imageReceiver2 = yoaVar.d;
                ImageReceiver imageReceiver3 = yoaVar.c;
                if (z && !z2 && (u87Var = yoaVar.n) != null && u87Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && yoaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = pl.J0(imageReceiver3.n());
                    yoaVar.a = J0;
                    CheckBoxBase checkBoxBase = yoaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = wtb.v(J0, wtb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                q9b q9bVar = (q9b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    q9bVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(Canvas canvas) {
        oua ouaVar = (oua) this.b;
        canvas.save();
        canvas.translate(ouaVar.a.getX(), ouaVar.a.getY());
        ouaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void accept(Object obj) {
        ((hs5) this.b).c((p63) obj);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                jic jicVar = (jic) obj;
                if (i == 1) {
                    jicVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    jicVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 8:
                sy4 sy4Var = (sy4) obj;
                if (i == 1) {
                    sy4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    sy4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                hg2 hg2Var = (hg2) obj;
                if (i == 1) {
                    hg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    hg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(fva fvaVar, float f, float f2) {
        adb adbVar;
        zcb zcbVar = (zcb) this.b;
        if (!zcbVar.v.y) {
            fvaVar.q = new ycb(zcbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(adbVar.getHeight(), 2.0d) + Math.pow(adbVar.getWidth(), 2.0d));
            ArrayList arrayList = zcbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((fva) obj).k(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(int i, int i2) {
        psa psaVar = (psa) this.b;
        psaVar.x = i;
        psaVar.y = i2;
        jsa jsaVar = psaVar.M;
        if (jsaVar != null) {
            jsaVar.invalidate();
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((c3b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 10:
                c5b c5bVar = (c5b) obj3;
                cec cecVar = (cec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = cecVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    f5b.l1(c5bVar.getContext(), false, 0L, c5bVar.c, (TL_stars.StarsTransaction) cecVar.H, c5bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new ywc());
                    return;
                } else {
                    return;
                }
            case 23:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((xkb) obj3).a0((cec) obj);
                return;
            default:
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ((syb) obj3).a0((cec) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((sb) this.b).a((Integer) obj);
    }

    @Override
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + pl.M(7.0f)) - (pl.M(14.0f) * pow), (rectF.bottom + pl.M(7.0f)) - (pl.M(14.0f) * pow), pl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final RecyclerView i(View view) {
        ((e5b) this.b).getClass();
        return ((c5b) view).a;
    }

    @Override
    public final void k(long j) {
        ((e0b) this.b).f();
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 15:
                pab pabVar = (pab) obj;
                pabVar.e.presentFragment(new StickersActivity(pabVar.d ? 1 : 0, null));
                qdVar.dismiss();
                return;
            case 16:
                pl.v1((qab) obj);
                qdVar.dismiss();
                return;
            case 27:
                ThemeActivity themeActivity = ((gub) obj).a;
                if (pl.Q1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean D0 = themeActivity.D0(i2);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    themeActivity.a.h(ThemeActivity.m0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.c0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    vtb O0 = wtb.O0("Blue");
                    vtb B0 = wtb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = wtb.n;
                    utb utbVar = (utb) sparseArray.get(b2);
                    if (utbVar != null) {
                        rtb rtbVar = new rtb();
                        rtbVar.c = "d";
                        rtbVar.a = "Blue_99_wp.jpg";
                        rtbVar.b = "Blue_99_wp.jpg";
                        utbVar.y = rtbVar;
                        O0.v(rtbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        wtb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        wtb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        wtb.s1(true);
                        return;
                    }
                }
                return;
            default:
                mwb mwbVar = ((qvb) obj).a;
                vtb vtbVar = mwbVar.g0;
                wtb.j0(vtbVar, mwbVar.w, true);
                wtb.o();
                wtb.r1(false, false);
                es7.e().k(274, vtbVar, Boolean.valueOf(mwbVar.h0), null, -1);
                mwbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        ogb ogbVar = (ogb) this.b;
        ohb ohbVar = ogbVar.a;
        eb9 eb9Var = ohbVar.P0;
        int i = ohbVar.c;
        if (eb9Var != null) {
            eb9Var.g(true);
        }
        if (ohbVar.q0()) {
            ohbVar.s.d();
        }
        if (ohbVar.H1 != null && ohbVar.C0 != null) {
            ohbVar.R1 = false;
            ohbVar.S1 = false;
            hd1 hd1Var = ohbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(false);
            }
            if (j <= 800) {
                ohbVar.f(false, true);
                ohbVar.d0(false);
                ohbVar.K0.b(false, true);
                eb9 eb9Var2 = ohbVar.P0;
                if (eb9Var2 != null) {
                    eb9Var2.g(true);
                }
                try {
                    ohbVar.H1.delete();
                    ohbVar.H1 = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            ohbVar.i0(false, true);
            wdb o = wdb.o(ohbVar.H1, str, j);
            o.J0 = ohbVar.w0;
            o.K0 = ohbVar.x0;
            o.A();
            ohbVar.f(false, true);
            ohbVar.d0(false);
            ohbVar.K0.b(false, true);
            eb9 eb9Var3 = ohbVar.P0;
            if (eb9Var3 != null) {
                eb9Var3.g(true);
            }
            if (ohbVar.B0.i()) {
                ohbVar.H1 = null;
                o.P = 1.0f;
                if (ohbVar.B0.l(o)) {
                    wdb a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
                    ohbVar.L1 = a;
                    ufb.a(i, a);
                    ohbVar.M1 = false;
                    int videoWidth = ohbVar.C0.getVideoWidth();
                    int videoHeight = ohbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        wdb wdbVar = ohbVar.L1;
                        wdbVar.k0 = videoWidth;
                        wdbVar.l0 = videoHeight;
                        wdbVar.z();
                    }
                }
                ohbVar.m0(true);
                return;
            }
            ohbVar.L1 = o;
            ufb.a(i, o);
            ohbVar.M1 = false;
            int videoWidth2 = ohbVar.C0.getVideoWidth();
            int videoHeight2 = ohbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                wdb wdbVar2 = ohbVar.L1;
                wdbVar2.k0 = videoWidth2;
                wdbVar2.l0 = videoHeight2;
                wdbVar2.z();
            }
            ohbVar.K(new mgb(ogbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                h71 h71Var = (h71) obj2;
                yjb yjbVar = (yjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < yjbVar.a.size(); i++) {
                    xjb xjbVar = (xjb) yjbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = xjbVar.a;
                    obj3.b = xjbVar.d;
                    obj3.c = xjbVar.e;
                    obj3.d = xjbVar.b;
                    obj3.e = xjbVar.c;
                    arrayList.add(obj3);
                }
                h71Var.a(arrayList);
                return;
            default:
                f9b f9bVar = (f9b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ve4.b("objimg: no objects");
                    return;
                }
                int i2 = ((dq5) list.get(0)).c;
                String[] strArr = m1f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    m1f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                f9bVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((dq5) list.get(0)).c);
                sb.append(" ");
                sb.append(f9bVar.d0);
                sb.append(" ");
                ep9.r(((dq5) list.get(0)).a, sb);
                tx3.g(f9bVar.d0);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int a;
        hib hibVar = (hib) this.b;
        int i = 0;
        gu5 I0 = pl.I0(d9dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hibVar.w.getLayoutParams();
        if (!hibVar.c) {
            i = d9dVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (hibVar.c) {
            a = d9dVar.a.f(2).d;
        } else {
            a = d9dVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        vhb vhbVar = hibVar.s;
        if (vhbVar != null) {
            vhbVar.requestLayout();
        }
        whb whbVar = hibVar.w;
        if (whbVar != null) {
            whbVar.requestLayout();
        }
        return d9d.b;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        ep9.d(recyclerView);
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
