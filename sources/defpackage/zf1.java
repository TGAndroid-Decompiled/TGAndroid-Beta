package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class zf1 extends e {
    public yf1 a;
    public px3 b;
    public pta c;
    public q6a d;
    public wie e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.B6));
    }

    @Override
    public final View createView(Context context) {
        yf1 yf1Var;
        wie wieVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, ki6.M0(2131751277, null), null, null);
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = b6f.h(this.currentAccount).f();
        }
        qzc qzcVar = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 12);
        t1Var.setOrientation(1);
        q6a q6aVar = new q6a(context, t1Var, wieVar, false);
        this.d = q6aVar;
        q6aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        cke.h(aje.U6, wieVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        yf1 yf1Var2 = new yf1(this, context, ki6.M0(2131750612, null), wieVar);
        this.a = yf1Var2;
        int i = aje.X5;
        cke.h(i, wieVar, yf1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new s6(this, (byte) 4));
        t1Var.addView(this.a, nqh.o(-1, -2));
        px3 px3Var = new px3(context, ki6.M0(2131748671, null), false, false, -1, this.e);
        this.b = px3Var;
        cke.h(i, wieVar, px3Var);
        this.b.d.setInputType(49153);
        this.b.d(new xf1(this, (byte) 1));
        t1Var.addView(this.b, nqh.o(-1, -2));
        if (qzcVar != null) {
            this.a.setText(qzcVar.first_name);
            ox3 ox3Var = this.a.d;
            ox3Var.setSelection(ox3Var.length());
            this.b.setText(qzcVar.last_name);
        }
        pta ptaVar = this.c;
        if (ptaVar != null && (yf1Var = this.a) != null) {
            ptaVar.a(!TextUtils.isEmpty(yf1Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final wie getResourceProvider() {
        return this.e;
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            oy0.APP_ERROR.a();
            yf1 yf1Var = this.a;
            int i = -this.f;
            this.f = i;
            nm.F3(i, yf1Var, null);
            return;
        }
        qzc f = b6f.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                ?? tLMethod = new TLMethod();
                tLMethod.first_name = charSequence;
                f.first_name = charSequence;
                tLMethod.last_name = charSequence2;
                f.last_name = charSequence2;
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = tLMethod.first_name;
                    b2.last_name = tLMethod.last_name;
                }
                b6f.h(this.currentAccount).u(true);
                yv7.f(this.currentAccount).k(yv7.l0, new Object[0]);
                yv7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ag1((byte) 2));
            }
        }
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        g0g onInsetsInternal = super.onInsetsInternal(view, g0gVar);
        int i = g0gVar.a.f(8).d;
        q6a q6aVar = this.d;
        if (q6aVar != null && i > this.mSystemInsets.d) {
            q6aVar.setPadding(q6aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!gj7.g1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            nm.J3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nm.i3(new xf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
