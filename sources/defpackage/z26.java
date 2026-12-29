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
public final class z26 extends dz0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public y26 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public gc2 n1;
    public ov o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public ukc v1;
    public ukc w1;
    public g8c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, j5 j5Var, e eVar, int i, ukc ukcVar, y26 y26Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = j5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    y26Var.a(mk7.w1(i3).n1(dc7.G1((ukc) B1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, B1, eVar, i, ukcVar, y26Var);
                    return;
                }
            }
            ze zeVar = new ze(3, null, context);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = mk7.w1(i3).n1(j);
            zeVar.setOnCancelListener(new x26(j5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new e95(zeVar, j5Var, y26Var, j, context, eVar, i, ukcVar)), (byte) 0));
            try {
                zeVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, ukc ukcVar, y26 y26Var) {
        int i2;
        tx5 tx5Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                d33 d33Var = new d33(eVar, arrayList, j, y26Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(d33Var);
                    return;
                } else {
                    d33Var.show();
                    return;
                }
            }
            return;
        }
        ?? dz0Var = new dz0(context, false);
        dz0Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        dz0Var.r1 = arrayList2;
        dz0Var.A1 = y26Var;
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
                    ukc ukcVar2 = (ukc) dz0Var.r1.get(i6);
                    if (dc7.G1(ukcVar2) == selfId) {
                        dz0Var.w1 = ukcVar2;
                        dz0Var.v1 = ukcVar2;
                        break;
                    }
                    i6++;
                }
            } else if (ukcVar != null) {
                long G1 = dc7.G1(ukcVar);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    ukc ukcVar3 = (ukc) dz0Var.r1.get(i7);
                    if (dc7.G1(ukcVar3) == G1) {
                        dz0Var.w1 = ukcVar3;
                        dz0Var.v1 = ukcVar3;
                        break;
                    }
                    i7++;
                }
            } else {
                dz0Var.v1 = (ukc) arrayList2.get(0);
            }
            Drawable drawable = dz0Var.k1;
            i2 = yle.v0(null, yle.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = yle.v0(null, yle.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            dz0Var.l1 = true;
            dz0Var.m1 = v0;
            dz0Var.v1 = (ukc) arrayList2.get(0);
            i2 = v0;
        }
        dz0Var.E(i2);
        if (dz0Var.u1 == 0) {
            ?? bkVar = new bk((z26) dz0Var, context);
            bkVar.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(bkVar);
            dz0Var.Q = nestedScrollView;
            tx5Var = bkVar;
        } else {
            tx5 tx5Var2 = new tx5((byte) 2, context, dz0Var);
            dz0Var.b = tx5Var2;
            tx5Var2.setWillNotDraw(false);
            ViewGroup viewGroup = dz0Var.b;
            int i8 = dz0Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            tx5Var = tx5Var2;
        }
        bxb O0 = mk7.w1(dz0Var.a).O0(Long.valueOf(-j));
        ov ovVar = new ov((byte) 26, context, (Object) dz0Var);
        dz0Var.o1 = ovVar;
        dz0Var.getContext();
        if (dz0Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ovVar.setLayoutManager(new xb6(i3, false));
        ovVar.setAdapter(new n82(dz0Var, context, (byte) 9));
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        ovVar.setEnabled(true);
        ovVar.setSelectorDrawableColor(0);
        ane.l(ovVar, 21, yle.u5, null);
        ovVar.setOnScrollListener(new fq2(dz0Var, (byte) 25));
        ovVar.setOnItemClickListener(new k0(dz0Var, O0, (byte) 14));
        if (i != 0) {
            tx5Var.addView(ovVar, euh.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            ovVar.setSelectorDrawableColor(0);
            ovVar.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            tx5Var.addView(imageView, euh.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        dz0Var.p1 = textView;
        nu8.w(textView, 1, 20.0f);
        if (i == 2) {
            ane.X(textView, yle.Wg, null);
        } else {
            ane.X(textView, yle.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (qe2.W(O0)) {
                textView.setText(fj6.M0(2131744323, null));
            } else {
                textView.setText(fj6.M0(2131744320, null));
            }
            tx5Var.addView(textView, euh.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(fj6.M0(2131742796, null));
            } else if (qe2.W(O0)) {
                textView.setText(fj6.M0(2131742886, null));
            } else {
                textView.setText(fj6.M0(2131742778, null));
            }
            tx5Var.addView(textView, euh.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(dz0Var.getContext());
        dz0Var.q1 = textView2;
        if (i == 2) {
            ane.X(textView2, yle.Xg, null);
        } else {
            ane.X(textView2, yle.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = dz0Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long G12 = dc7.G1((ukc) dz0Var.r1.get(i9));
            if (G12 < 0) {
                bxb O02 = mk7.w1(dz0Var.a).O0(Long.valueOf(-G12));
                if (!qe2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        dz0Var.q1.setMovementMethod(new jm((byte) 0));
        ane.G(dz0Var.q1, yle.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (qe2.T(O0) && !O0.megagroup) {
                sb.append(fj6.M0(2131742868, null));
            } else {
                sb.append(fj6.M0(2131742743, null));
            }
            if (dz0Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(fj6.M0(2131742853, null));
            } else {
                dz0Var.o1.setVisibility(8);
            }
            dz0Var.q1.setText(sb);
            dz0Var.q1.setGravity(49);
            tx5Var.addView(dz0Var.q1, euh.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = dz0Var.q1;
            if (z) {
                textView3.setText(fj6.M0(2131742741, null));
            } else {
                textView3.setText(fj6.M0(2131742742, null));
            }
            TextView textView4 = dz0Var.q1;
            if (fj6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            tx5Var.addView(dz0Var.q1, euh.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            ov ovVar2 = dz0Var.o1;
            if (dz0Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            tx5Var.addView(ovVar2, euh.t(i5, 95, 49, 0, 6, 0, 0));
        }
        gc2 gc2Var = new gc2((z26) dz0Var, context, false);
        dz0Var.n1 = gc2Var;
        ((View) gc2Var.d).setOnClickListener(new wy5(dz0Var, y26Var, (byte) 3));
        if (dz0Var.u1 == 0) {
            tx5Var.addView(gc2Var, euh.t(-1, 50, 51, 0, 0, 0, 0));
            gc2 gc2Var2 = new gc2((z26) dz0Var, context, true);
            if (qe2.W(O0)) {
                gc2Var2.a(fj6.M0(2131742872, null), false);
            } else {
                gc2Var2.a(fj6.M0(2131742751, null), false);
            }
            ((View) gc2Var2.d).setOnClickListener(new t35(dz0Var, (byte) 18));
            tx5Var.addView(gc2Var2, euh.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            tx5Var.addView(gc2Var, euh.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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

    public static void z0(Activity activity, long j, j5 j5Var, tm7 tm7Var) {
        int i = E1;
        int i2 = j5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            tm7Var.n(z);
            return;
        }
        ze zeVar = new ze(3, null, activity);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i2).n1(j);
        zeVar.setOnCancelListener(new x26(j5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wu0(zeVar, j, j5Var, tm7Var)), (byte) 1));
        try {
            zeVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void C() {
        super.C();
        g8c g8cVar = this.x1;
        if (g8cVar != null) {
            y26 y26Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            y26Var.a(g8cVar, z, this.y1, false);
        }
    }

    public final void C0(bxb bxbVar, boolean z) {
        String str;
        gc2 gc2Var = this.n1;
        if (this.u1 == 0) {
            if (qe2.W(bxbVar)) {
                gc2Var.a(fj6.a0("VoipChannelStartVoiceChat", null, 2131742865, new Object[0]), z);
                return;
            } else {
                gc2Var.a(fj6.a0("VoipGroupStartVoiceChat", null, 2131742734, new Object[0]), z);
                return;
            }
        }
        long G1 = dc7.G1(this.v1);
        boolean D = gj3.D(G1);
        int i = this.a;
        if (D) {
            gc2Var.a(fj6.a0("VoipGroupContinueAs", null, 2131742801, faf.k(mk7.w1(i).b2(Long.valueOf(G1)), true)), z);
            return;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-G1));
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        gc2Var.a(fj6.a0("VoipGroupContinueAs", null, 2131742801, str), z);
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
            mg9 mg9Var = (mg9) ovVar.J(childAt);
            int top = childAt.getTop() - nm.M(9.0f);
            if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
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
            int v0 = yle.v0(null, yle.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
