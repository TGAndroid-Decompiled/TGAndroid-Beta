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
public final class woa implements hr5, c2d, jic, gz4, xz2, sa4, nic, z78, kg0, OnSuccessListener, md, aib, iva, CameraController.VideoTakeCallback, kw7, kv2, Vector.TLDeserializer, kqa {
    public final byte a;
    public final Object b;

    public woa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        View view = ((r0b) this.b).b;
        if (view instanceof em1) {
            ((em1) view).W();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        s87 s87Var;
        k79 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xoa xoaVar = (xoa) obj;
                ImageReceiver imageReceiver2 = xoaVar.d;
                ImageReceiver imageReceiver3 = xoaVar.c;
                if (z && !z2 && (s87Var = xoaVar.n) != null && s87Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && xoaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = ol.J0(imageReceiver3.n());
                    xoaVar.a = J0;
                    CheckBoxBase checkBoxBase = xoaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = wtb.v(J0, wtb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                p9b p9bVar = (p9b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    p9bVar.q(y);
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
        nua nuaVar = (nua) this.b;
        canvas.save();
        canvas.translate(nuaVar.a.getX(), nuaVar.a.getY());
        nuaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void accept(Object obj) {
        ((fs5) this.b).c((o63) obj);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                iic iicVar = (iic) obj;
                if (i == 1) {
                    iicVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    iicVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 8:
                qy4 qy4Var = (qy4) obj;
                if (i == 1) {
                    qy4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    qy4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                gg2 gg2Var = (gg2) obj;
                if (i == 1) {
                    gg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    gg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(eva evaVar, float f, float f2) {
        zcb zcbVar;
        ycb ycbVar = (ycb) this.b;
        if (!ycbVar.v.y) {
            evaVar.q = new xcb(ycbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(zcbVar.getHeight(), 2.0d) + Math.pow(zcbVar.getWidth(), 2.0d));
            ArrayList arrayList = ycbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((eva) obj).k(f, f2, sqrt, false);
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
        osa osaVar = (osa) this.b;
        osaVar.x = i;
        osaVar.y = i2;
        isa isaVar = osaVar.M;
        if (isaVar != null) {
            isaVar.invalidate();
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((b3b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 10:
                b5b b5bVar = (b5b) obj3;
                bec becVar = (bec) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = becVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    e5b.l1(b5bVar.getContext(), false, 0L, b5bVar.c, (TL_stars.StarsTransaction) becVar.H, b5bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new xwc());
                    return;
                } else {
                    return;
                }
            case 23:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((wkb) obj3).a0((bec) obj);
                return;
            default:
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ((syb) obj3).a0((bec) obj, (View) obj2);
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
        path.addCircle((rectF.right + ol.M(7.0f)) - (ol.M(14.0f) * pow), (rectF.bottom + ol.M(7.0f)) - (ol.M(14.0f) * pow), ol.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final RecyclerView i(View view) {
        ((d5b) this.b).getClass();
        return ((b5b) view).a;
    }

    @Override
    public final void k(long j) {
        ((d0b) this.b).f();
    }

    @Override
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 15:
                oab oabVar = (oab) obj;
                oabVar.e.presentFragment(new StickersActivity(oabVar.d ? 1 : 0, null));
                pdVar.dismiss();
                return;
            case 16:
                ol.u1((pab) obj);
                pdVar.dismiss();
                return;
            case 27:
                ThemeActivity themeActivity = ((gub) obj).a;
                if (ol.P1()) {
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
                        qtb qtbVar = new qtb();
                        qtbVar.c = "d";
                        qtbVar.a = "Blue_99_wp.jpg";
                        qtbVar.b = "Blue_99_wp.jpg";
                        utbVar.y = qtbVar;
                        O0.v(qtbVar);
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
                ds7.e().k(274, vtbVar, Boolean.valueOf(mwbVar.h0), null, -1);
                mwbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        ngb ngbVar = (ngb) this.b;
        nhb nhbVar = ngbVar.a;
        db9 db9Var = nhbVar.P0;
        int i = nhbVar.c;
        if (db9Var != null) {
            db9Var.g(true);
        }
        if (nhbVar.q0()) {
            nhbVar.s.d();
        }
        if (nhbVar.H1 != null && nhbVar.C0 != null) {
            nhbVar.R1 = false;
            nhbVar.S1 = false;
            gd1 gd1Var = nhbVar.D0;
            if (gd1Var != null) {
                gd1Var.g(false);
            }
            if (j <= 800) {
                nhbVar.f(false, true);
                nhbVar.d0(false);
                nhbVar.K0.b(false, true);
                db9 db9Var2 = nhbVar.P0;
                if (db9Var2 != null) {
                    db9Var2.g(true);
                }
                try {
                    nhbVar.H1.delete();
                    nhbVar.H1 = null;
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            nhbVar.i0(false, true);
            vdb o = vdb.o(nhbVar.H1, str, j);
            o.J0 = nhbVar.w0;
            o.K0 = nhbVar.x0;
            o.A();
            nhbVar.f(false, true);
            nhbVar.d0(false);
            nhbVar.K0.b(false, true);
            db9 db9Var3 = nhbVar.P0;
            if (db9Var3 != null) {
                db9Var3.g(true);
            }
            if (nhbVar.B0.i()) {
                nhbVar.H1 = null;
                o.P = 1.0f;
                if (nhbVar.B0.l(o)) {
                    vdb a = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
                    nhbVar.L1 = a;
                    tfb.a(i, a);
                    nhbVar.M1 = false;
                    int videoWidth = nhbVar.C0.getVideoWidth();
                    int videoHeight = nhbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        vdb vdbVar = nhbVar.L1;
                        vdbVar.k0 = videoWidth;
                        vdbVar.l0 = videoHeight;
                        vdbVar.z();
                    }
                }
                nhbVar.m0(true);
                return;
            }
            nhbVar.L1 = o;
            tfb.a(i, o);
            nhbVar.M1 = false;
            int videoWidth2 = nhbVar.C0.getVideoWidth();
            int videoHeight2 = nhbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                vdb vdbVar2 = nhbVar.L1;
                vdbVar2.k0 = videoWidth2;
                vdbVar2.l0 = videoHeight2;
                vdbVar2.z();
            }
            nhbVar.K(new lgb(ngbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                g71 g71Var = (g71) obj2;
                xjb xjbVar = (xjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < xjbVar.a.size(); i++) {
                    wjb wjbVar = (wjb) xjbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = wjbVar.a;
                    obj3.b = wjbVar.d;
                    obj3.c = wjbVar.e;
                    obj3.d = wjbVar.b;
                    obj3.e = wjbVar.c;
                    arrayList.add(obj3);
                }
                g71Var.a(arrayList);
                return;
            default:
                e9b e9bVar = (e9b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ue4.b("objimg: no objects");
                    return;
                }
                int i2 = ((bq5) list.get(0)).c;
                String[] strArr = m1f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    m1f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                e9bVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((bq5) list.get(0)).c);
                sb.append(" ");
                sb.append(e9bVar.d0);
                sb.append(" ");
                cn9.s(((bq5) list.get(0)).a, sb);
                sx3.g(e9bVar.d0);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int a;
        gib gibVar = (gib) this.b;
        int i = 0;
        eu5 I0 = ol.I0(d9dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gibVar.w.getLayoutParams();
        if (!gibVar.c) {
            i = d9dVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (gibVar.c) {
            a = d9dVar.a.f(2).d;
        } else {
            a = d9dVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        uhb uhbVar = gibVar.s;
        if (uhbVar != null) {
            uhbVar.requestLayout();
        }
        vhb vhbVar = gibVar.w;
        if (vhbVar != null) {
            vhbVar.requestLayout();
        }
        return d9d.b;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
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
