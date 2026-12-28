package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class y26 extends dz0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public x26 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public fc2 n1;
    public ov o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public cic v1;
    public cic w1;
    public p5c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, j5 j5Var, e eVar, int i, cic cicVar, x26 x26Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = j5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    x26Var.a(gj7.w1(i3).n1(xa7.G1((cic) B1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, B1, eVar, i, cicVar, x26Var);
                    return;
                }
            }
            ze zeVar = new ze(3, null, context);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gj7.w1(i3).n1(j);
            zeVar.setOnCancelListener(new w26(j5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new d95(zeVar, j5Var, x26Var, j, context, eVar, i, cicVar)), (byte) 0));
            try {
                zeVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, cic cicVar, x26 x26Var) {
        int i2;
        sx5 sx5Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                c33 c33Var = new c33(eVar, arrayList, j, x26Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(c33Var);
                    return;
                } else {
                    c33Var.show();
                    return;
                }
            }
            return;
        }
        ?? dz0Var = new dz0(context, false);
        dz0Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        dz0Var.r1 = arrayList2;
        dz0Var.A1 = x26Var;
        dz0Var.u1 = i;
        Drawable e = h50.e(context, 2131232760);
        dz0Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    cic cicVar2 = (cic) dz0Var.r1.get(i6);
                    if (xa7.G1(cicVar2) == selfId) {
                        dz0Var.w1 = cicVar2;
                        dz0Var.v1 = cicVar2;
                        break;
                    }
                    i6++;
                }
            } else if (cicVar != null) {
                long G1 = xa7.G1(cicVar);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    cic cicVar3 = (cic) dz0Var.r1.get(i7);
                    if (xa7.G1(cicVar3) == G1) {
                        dz0Var.w1 = cicVar3;
                        dz0Var.v1 = cicVar3;
                        break;
                    }
                    i7++;
                }
            } else {
                dz0Var.v1 = (cic) arrayList2.get(0);
            }
            Drawable drawable = dz0Var.k1;
            i2 = aje.v0(null, aje.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = aje.v0(null, aje.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            dz0Var.l1 = true;
            dz0Var.m1 = v0;
            dz0Var.v1 = (cic) arrayList2.get(0);
            i2 = v0;
        }
        dz0Var.E(i2);
        if (dz0Var.u1 == 0) {
            ?? bkVar = new bk((y26) dz0Var, context);
            bkVar.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(bkVar);
            dz0Var.Q = nestedScrollView;
            sx5Var = bkVar;
        } else {
            sx5 sx5Var2 = new sx5((byte) 2, context, dz0Var);
            dz0Var.b = sx5Var2;
            sx5Var2.setWillNotDraw(false);
            ViewGroup viewGroup = dz0Var.b;
            int i8 = dz0Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            sx5Var = sx5Var2;
        }
        tub O0 = gj7.w1(dz0Var.a).O0(Long.valueOf(-j));
        ov ovVar = new ov((byte) 26, context, (Object) dz0Var);
        dz0Var.o1 = ovVar;
        dz0Var.getContext();
        if (dz0Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ovVar.setLayoutManager(new tb6(i3, false));
        ovVar.setAdapter(new m82(dz0Var, context, (byte) 9));
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        ovVar.setEnabled(true);
        ovVar.setSelectorDrawableColor(0);
        cke.l(ovVar, 21, aje.u5, null);
        ovVar.setOnScrollListener(new eq2(dz0Var, (byte) 25));
        ovVar.setOnItemClickListener(new k0(dz0Var, O0, (byte) 14));
        if (i != 0) {
            sx5Var.addView(ovVar, nqh.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            ovVar.setSelectorDrawableColor(0);
            ovVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            sx5Var.addView(imageView, nqh.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        dz0Var.p1 = textView;
        vs8.w(textView, 1, 20.0f);
        if (i == 2) {
            cke.X(textView, aje.Wg, null);
        } else {
            cke.X(textView, aje.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (pe2.W(O0)) {
                textView.setText(ki6.M0(2131744356, null));
            } else {
                textView.setText(ki6.M0(2131744353, null));
            }
            sx5Var.addView(textView, nqh.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(ki6.M0(2131742831, null));
            } else if (pe2.W(O0)) {
                textView.setText(ki6.M0(2131742921, null));
            } else {
                textView.setText(ki6.M0(2131742813, null));
            }
            sx5Var.addView(textView, nqh.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(dz0Var.getContext());
        dz0Var.q1 = textView2;
        if (i == 2) {
            cke.X(textView2, aje.Xg, null);
        } else {
            cke.X(textView2, aje.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = dz0Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long G12 = xa7.G1((cic) dz0Var.r1.get(i9));
            if (G12 < 0) {
                tub O02 = gj7.w1(dz0Var.a).O0(Long.valueOf(-G12));
                if (!pe2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        dz0Var.q1.setMovementMethod(new jm((byte) 0));
        cke.G(dz0Var.q1, aje.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (pe2.T(O0) && !O0.megagroup) {
                sb.append(ki6.M0(2131742903, null));
            } else {
                sb.append(ki6.M0(2131742778, null));
            }
            if (dz0Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(ki6.M0(2131742888, null));
            } else {
                dz0Var.o1.setVisibility(8);
            }
            dz0Var.q1.setText(sb);
            dz0Var.q1.setGravity(49);
            sx5Var.addView(dz0Var.q1, nqh.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = dz0Var.q1;
            if (z) {
                textView3.setText(ki6.M0(2131742776, null));
            } else {
                textView3.setText(ki6.M0(2131742777, null));
            }
            TextView textView4 = dz0Var.q1;
            if (ki6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            sx5Var.addView(dz0Var.q1, nqh.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            ov ovVar2 = dz0Var.o1;
            if (dz0Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            sx5Var.addView(ovVar2, nqh.t(i5, 95, 49, 0, 6, 0, 0));
        }
        fc2 fc2Var = new fc2((y26) dz0Var, context, false);
        dz0Var.n1 = fc2Var;
        ((View) fc2Var.d).setOnClickListener(new vy5(dz0Var, x26Var, (byte) 3));
        if (dz0Var.u1 == 0) {
            sx5Var.addView(fc2Var, nqh.t(-1, 50, 51, 0, 0, 0, 0));
            fc2 fc2Var2 = new fc2((y26) dz0Var, context, true);
            if (pe2.W(O0)) {
                fc2Var2.a(ki6.M0(2131742907, null), false);
            } else {
                fc2Var2.a(ki6.M0(2131742786, null), false);
            }
            ((View) fc2Var2.d).setOnClickListener(new s35(dz0Var, (byte) 18));
            sx5Var.addView(fc2Var2, nqh.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            sx5Var.addView(fc2Var, nqh.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        dz0Var.C0(O0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(dz0Var);
                return;
            }
            return;
        }
        dz0Var.show();
    }

    public static void z0(Activity activity, long j, j5 j5Var, ol7 ol7Var) {
        int i = E1;
        int i2 = j5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            ol7Var.n(z);
            return;
        }
        ze zeVar = new ze(3, null, activity);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i2).n1(j);
        zeVar.setOnCancelListener(new w26(j5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wu0(zeVar, j, j5Var, ol7Var)), (byte) 1));
        try {
            zeVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void C() {
        super.C();
        p5c p5cVar = this.x1;
        if (p5cVar != null) {
            x26 x26Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            x26Var.a(p5cVar, z, this.y1, false);
        }
    }

    public final void C0(tub tubVar, boolean z) {
        String str;
        fc2 fc2Var = this.n1;
        if (this.u1 == 0) {
            if (pe2.W(tubVar)) {
                fc2Var.a(ki6.a0("VoipChannelStartVoiceChat", null, 2131742900, new Object[0]), z);
                return;
            } else {
                fc2Var.a(ki6.a0("VoipGroupStartVoiceChat", null, 2131742769, new Object[0]), z);
                return;
            }
        }
        long G1 = xa7.G1(this.v1);
        boolean D = fj3.D(G1);
        int i = this.a;
        if (D) {
            fc2Var.a(ki6.a0("VoipGroupContinueAs", null, 2131742836, n6f.k(gj7.w1(i).b2(Long.valueOf(G1)), true)), z);
            return;
        }
        tub O0 = gj7.w1(i).O0(Long.valueOf(-G1));
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        fc2Var.a(ki6.a0("VoipGroupContinueAs", null, 2131742836, str), z);
    }

    public final void D0() {
        ov ovVar = this.o1;
        if (this.u1 != 0) {
            if (ovVar.getChildCount() <= 0) {
                int paddingTop = ovVar.getPaddingTop();
                this.t1 = paddingTop;
                ovVar.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = ovVar.getChildAt(0);
            ue9 ue9Var = (ue9) ovVar.J(childAt);
            int top = childAt.getTop() - nm.M(9.0f);
            if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(nm.M(19.0f) + top);
                this.q1.setTranslationY(nm.M(56.0f) + top);
                this.t1 = i;
                ovVar.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void m0() {
        Drawable drawable;
        super.m0();
        try {
            int v0 = aje.v0(null, aje.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
