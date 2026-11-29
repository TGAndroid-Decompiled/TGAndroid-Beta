package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_agent;
public final class xc extends LinearLayout {
    public final wc a;
    public final u99 b;
    public final vc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final jo h;
    public final sc n;
    public int r;
    public final bd s;

    public xc(bd bdVar, Context context) {
        super(context);
        int i;
        int i2;
        boolean o;
        int i3;
        int i4;
        int i5;
        this.s = bdVar;
        this.r = -1;
        setOrientation(1);
        int i6 = brb.E8;
        wqb wqbVar = bdVar.d;
        int v0 = brb.v0(i6, wqbVar);
        int p1 = brb.p1(0.5f, v0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView k = te4.k(context, 2131232754);
        k.setScaleType(ImageView.ScaleType.CENTER);
        k.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        frameLayout.addView(k, dve.d(24, 24.0f, i | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        wc wcVar = new wc(context, (byte) 0);
        this.a = wcVar;
        wcVar.setTextSize(1, 16.0f);
        wcVar.setTextColor(v0);
        wcVar.setHintTextColor(p1);
        wcVar.setCursorColor(brb.v0(brb.Fi, wqbVar));
        wcVar.setCursorSize(hm.L(18.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setSingleLine();
        wcVar.setInputType(524289);
        wcVar.setImeOptions(268435459);
        wcVar.setHint(nd6.M0(2131754280, null));
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        wcVar.setGravity(i2 | 16);
        wcVar.setOnEditorActionListener(new j(this, (byte) 2));
        wcVar.addTextChangedListener(new b7(this, (byte) 1));
        frameLayout.addView(wcVar, dve.d(-1, -1.0f, 119, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, dve.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(brb.p1(0.1f, v0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, hm.L(0.5f))));
        u99 u99Var = new u99(context, wqbVar);
        this.b = u99Var;
        u99Var.setLayoutManager(new v66());
        vc vcVar = new vc(bdVar);
        this.c = vcVar;
        u99Var.setAdapter(vcVar);
        u99Var.setVerticalScrollBarEnabled(false);
        u99Var.setOverScrollMode(2);
        u99Var.setItemAnimator(null);
        u99Var.setClipToPadding(false);
        u99Var.setPadding(0, hm.L(2.0f), 0, hm.L(2.0f));
        u99Var.setSelectorDrawableColor(brb.p1(0.06f, v0));
        u99Var.setOnItemClickListener(new u(this, (byte) 3));
        u99Var.j(new y(this, (byte) 2));
        addView(u99Var, dve.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        if (o) {
            i3 = 1023410176;
        } else {
            i3 = 251658240;
        }
        view2.setBackgroundColor(i3);
        addView(view2, dve.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(v0);
        textView.setText(nd6.M0(2131754288, null));
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout2.addView(textView, dve.e(-2, -2, i4 | 16));
        jo joVar = new jo(context, false, true, true);
        this.h = joVar;
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTextColor(v0);
        if (nd6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        joVar.setGravity(i5);
        joVar.b(0.6f, 240L, r53.h);
        frameLayout2.addView(joVar, dve.e(120, 20, (nd6.a0 ? 3 : 5) | 16));
        linearLayout.addView(frameLayout2, dve.o(-1, 20));
        sc scVar = new sc(context, wqbVar);
        this.n = scVar;
        scVar.setListener(new m0(this, (byte) 9));
        linearLayout.addView(scVar, dve.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, dve.o(-1, 84));
    }

    public final void a() {
        v66 v66Var;
        bd bdVar = this.s;
        if (!bdVar.K && !bdVar.J && (v66Var = (v66) this.b.getLayoutManager()) != null && v66Var.M0() >= this.c.b() - 4) {
            bdVar.k(false);
        }
    }

    public final void b(int i, boolean z) {
        boolean z2;
        String M0;
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        boolean z3 = false;
        if (i > i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r = i;
        String str = nc.i[i];
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1289163222:
                if (str.equals("expert")) {
                    c = 0;
                    break;
                }
                break;
            case 3135580:
                if (str.equals("fast")) {
                    c = 1;
                    break;
                }
                break;
            case 111384492:
                if (str.equals("ultra")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                M0 = nd6.M0(2131754287, null);
                break;
            case 1:
                M0 = nd6.M0(2131754286, null);
                break;
            case 2:
                M0 = nd6.M0(2131754283, null);
                break;
            default:
                M0 = nd6.M0(2131754285, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z3 = true;
        }
        this.h.c(M0, z3, !z2);
    }

    public final void c() {
        boolean z;
        bd bdVar = this.s;
        ArrayList arrayList = bdVar.Q;
        ArrayList arrayList2 = bdVar.S;
        arrayList2.clear();
        if (TextUtils.isEmpty(bdVar.H) && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList2.add(new yc(3, null, nd6.M0(2131754277, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_agent.agentModel agentmodel = (TL_agent.agentModel) obj;
                TL_agent.agentModel f = bd.f(agentmodel.id, bdVar.N);
                if (f != null) {
                    agentmodel = f;
                }
                arrayList2.add(new yc(0, agentmodel, null));
            }
            arrayList2.add(new yc(3, null, nd6.M0(2131754279, null)));
        }
        ArrayList arrayList3 = bdVar.G;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            TL_agent.agentModel agentmodel2 = (TL_agent.agentModel) obj2;
            if (!z || bd.f(agentmodel2.id, arrayList) == null) {
                arrayList2.add(new yc(0, agentmodel2, null));
                i2++;
            }
        }
        if (!bdVar.K && bdVar.J) {
            if (i2 == 0 && !z) {
                arrayList2.add(new yc(2, null, null));
            }
        } else {
            arrayList2.add(new yc(1, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        int i;
        float f;
        bd bdVar = this.s;
        TL_agent.settings settingsVar = bdVar.y.d;
        boolean z2 = false;
        if (settingsVar != null && settingsVar.effort_supported) {
            i = 0;
        } else {
            i = 8;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = bdVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (TextUtils.equals(nc.i[i2], b)) {
                    break;
                }
                i2++;
            } else {
                i2 = 1;
                break;
            }
        }
        b(i2, z);
        sc scVar = this.n;
        if (!scVar.E && !scVar.F) {
            ValueAnimator valueAnimator = scVar.s;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                float f2 = i2;
                if (Math.abs(scVar.e - f2) >= 0.001f) {
                    if (z) {
                        scVar.a(i2);
                        return;
                    }
                    scVar.e = f2;
                    if (f2 > scVar.b - 1.5f) {
                        z2 = true;
                    }
                    scVar.r = z2;
                    if (z2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    scVar.n = f;
                    scVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        int L;
        int max = Math.max(1, hm.L(0.5f)) + hm.L(48.0f);
        bd bdVar = this.s;
        TL_agent.settings settingsVar = bdVar.y.d;
        if (settingsVar != null && settingsVar.effort_supported) {
            max += hm.L(96.0f);
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            size = Integer.MAX_VALUE;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        int L2 = hm.L(4.0f);
        ArrayList arrayList = bdVar.S;
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            byte b = ((yc) obj).a;
            if (b != 2) {
                if (b != 3) {
                    L = hm.L(55.0f);
                } else {
                    L = hm.L(26.0f);
                }
            } else {
                L = hm.L(48.0f);
            }
            L2 += L;
            if (L2 > hm.L(305.0f)) {
                break;
            }
        }
        if (!bdVar.J || bdVar.K) {
            L2 = hm.L(305.0f);
        }
        int max2 = Math.max(hm.L(55.0f), Math.min(Math.min(L2, hm.L(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, 1073741824));
    }
}
