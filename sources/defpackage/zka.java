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
public final class zka implements si7, nq5, b1d, jhc, my4, ez2, y94, nhc, g78, xf0, OnSuccessListener, ed, ehb, mua, CameraController.VideoTakeCallback, rv7, ru2, Vector.TLDeserializer, rpa {
    public final byte a;
    public final Object b;

    public zka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        coa coaVar = ((bla) this.b).d;
        coa.b(coaVar).q(coaVar.m1, str, new uka(coaVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((lr5) this.b).c((v53) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        rta rtaVar = (rta) this.b;
        canvas.save();
        canvas.translate(rtaVar.a.getX(), rtaVar.a.getY());
        rtaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        z77 z77Var;
        o69 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                foa foaVar = (foa) obj;
                ImageReceiver imageReceiver2 = foaVar.d;
                ImageReceiver imageReceiver3 = foaVar.c;
                if (z && !z2 && (z77Var = foaVar.n) != null && z77Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && foaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = gl.J0(imageReceiver3.n());
                    foaVar.a = J0;
                    CheckBoxBase checkBoxBase = foaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = zsb.v(J0, zsb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                t8b t8bVar = (t8b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    t8bVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ihc ihcVar = (ihc) obj;
                if (i == 1) {
                    ihcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ihcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 9:
                wx4 wx4Var = (wx4) obj;
                if (i == 1) {
                    wx4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    wx4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                tf2 tf2Var = (tf2) obj;
                if (i == 1) {
                    tf2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    tf2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return tpa.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(iua iuaVar, float f, float f2) {
        dcb dcbVar;
        ccb ccbVar = (ccb) this.b;
        if (!ccbVar.v.y) {
            iuaVar.q = new bcb(ccbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(dcbVar.getHeight(), 2.0d) + Math.pow(dcbVar.getWidth(), 2.0d));
            ArrayList arrayList = ccbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((iua) obj).k(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final RecyclerView f(View view) {
        ((h4b) this.b).getClass();
        return ((f4b) view).a;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((rb) this.b).a((Integer) obj);
    }

    @Override
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + gl.M(7.0f)) - (gl.M(14.0f) * pow), (rectF.bottom + gl.M(7.0f)) - (gl.M(14.0f) * pow), gl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void i(int i, int i2) {
        sra sraVar = (sra) this.b;
        sraVar.x = i;
        sraVar.y = i2;
        ev8 ev8Var = sraVar.M;
        if (ev8Var != null) {
            ev8Var.invalidate();
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((f2b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 11:
                f4b f4bVar = (f4b) obj3;
                cdc cdcVar = (cdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = cdcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    i4b.k1(f4bVar.getContext(), false, 0L, f4bVar.c, (TL_stars.StarsTransaction) cdcVar.H, f4bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new zvc());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((akb) obj3).Z((cdc) obj);
                return;
        }
    }

    @Override
    public final void m(long j) {
        ((hza) this.b).f();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        rfb rfbVar = (rfb) this.b;
        rgb rgbVar = rfbVar.a;
        ia9 ia9Var = rgbVar.P0;
        int i = rgbVar.c;
        if (ia9Var != null) {
            ia9Var.g(true);
        }
        if (rgbVar.q0()) {
            rgbVar.s.d();
        }
        if (rgbVar.H1 != null && rgbVar.C0 != null) {
            rgbVar.R1 = false;
            rgbVar.S1 = false;
            uc1 uc1Var = rgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(false);
            }
            if (j <= 800) {
                rgbVar.f(false, true);
                rgbVar.d0(false);
                rgbVar.K0.b(false, true);
                ia9 ia9Var2 = rgbVar.P0;
                if (ia9Var2 != null) {
                    ia9Var2.g(true);
                }
                try {
                    rgbVar.H1.delete();
                    rgbVar.H1 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            rgbVar.i0(false, true);
            zcb o = zcb.o(rgbVar.H1, str, j);
            o.J0 = rgbVar.w0;
            o.K0 = rgbVar.x0;
            o.A();
            rgbVar.f(false, true);
            rgbVar.d0(false);
            rgbVar.K0.b(false, true);
            ia9 ia9Var3 = rgbVar.P0;
            if (ia9Var3 != null) {
                ia9Var3.g(true);
            }
            if (rgbVar.B0.i()) {
                rgbVar.H1 = null;
                o.P = 1.0f;
                if (rgbVar.B0.l(o)) {
                    zcb a = zcb.a(rgbVar.B0.getLayout(), rgbVar.B0.getContent());
                    rgbVar.L1 = a;
                    xeb.a(i, a);
                    rgbVar.M1 = false;
                    int videoWidth = rgbVar.C0.getVideoWidth();
                    int videoHeight = rgbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        zcb zcbVar = rgbVar.L1;
                        zcbVar.k0 = videoWidth;
                        zcbVar.l0 = videoHeight;
                        zcbVar.z();
                    }
                }
                rgbVar.m0(true);
                return;
            }
            rgbVar.L1 = o;
            xeb.a(i, o);
            rgbVar.M1 = false;
            int videoWidth2 = rgbVar.C0.getVideoWidth();
            int videoHeight2 = rgbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                zcb zcbVar2 = rgbVar.L1;
                zcbVar2.k0 = videoWidth2;
                zcbVar2.l0 = videoHeight2;
                zcbVar2.z();
            }
            rgbVar.K(new pfb(rfbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u61 u61Var = (u61) obj2;
                bjb bjbVar = (bjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < bjbVar.a.size(); i++) {
                    ajb ajbVar = (ajb) bjbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = ajbVar.a;
                    obj3.b = ajbVar.d;
                    obj3.c = ajbVar.e;
                    obj3.d = ajbVar.b;
                    obj3.e = ajbVar.c;
                    arrayList.add(obj3);
                }
                u61Var.a(arrayList);
                return;
            default:
                i8b i8bVar = (i8b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    zd4.b("objimg: no objects");
                    return;
                }
                int i2 = ((hp5) list.get(0)).c;
                String[] strArr = l0f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    l0f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                i8bVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((hp5) list.get(0)).c);
                sb.append(" ");
                sb.append(i8bVar.d0);
                sb.append(" ");
                jm9.r(((hp5) list.get(0)).a, sb);
                yw3.g(i8bVar.d0);
                return;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        jm9.d(recyclerView);
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        int a;
        khb khbVar = (khb) this.b;
        int i = 0;
        kt5 I0 = gl.I0(b8dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) khbVar.w.getLayoutParams();
        if (!khbVar.c) {
            i = b8dVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (khbVar.c) {
            a = b8dVar.a.f(2).d;
        } else {
            a = b8dVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        ygb ygbVar = khbVar.s;
        if (ygbVar != null) {
            ygbVar.requestLayout();
        }
        zgb zgbVar = khbVar.w;
        if (zgbVar != null) {
            zgbVar.requestLayout();
        }
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 16:
                s9b s9bVar = (s9b) obj;
                s9bVar.e.presentFragment(new StickersActivity(s9bVar.d ? 1 : 0, null));
                hdVar.dismiss();
                return;
            case 17:
                gl.u1((t9b) obj);
                hdVar.dismiss();
                return;
            case 28:
                ThemeActivity themeActivity = ((jtb) obj).a;
                if (gl.P1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean C0 = themeActivity.C0(i2);
                if (themeActivity.B0(17, true)) {
                    C0 = true;
                }
                if (C0) {
                    themeActivity.a.h(ThemeActivity.l0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.b0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    ysb O0 = zsb.O0("Blue");
                    ysb B0 = zsb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = zsb.n;
                    xsb xsbVar = (xsb) sparseArray.get(b2);
                    if (xsbVar != null) {
                        usb usbVar = new usb();
                        usbVar.c = "d";
                        usbVar.a = "Blue_99_wp.jpg";
                        usbVar.b = "Blue_99_wp.jpg";
                        xsbVar.y = usbVar;
                        O0.v(usbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        zsb.x1(O0, true, false, true, false, false);
                        themeActivity.c.H1(O0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        zsb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        zsb.s1(true);
                        return;
                    }
                }
                return;
            default:
                pvb pvbVar = ((tub) obj).a;
                ysb ysbVar = pvbVar.g0;
                zsb.j0(ysbVar, pvbVar.w, true);
                zsb.o();
                zsb.r1(false, false);
                kr7.e().k(274, ysbVar, Boolean.valueOf(pvbVar.h0), null, -1);
                pvbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        View view = ((vza) this.b).b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
        }
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
