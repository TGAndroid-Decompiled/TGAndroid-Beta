package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vv0 extends e {
    public final byte a;
    public Object b;

    public vv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new e87(this, this, getLayoutContainer(), j);
    }

    public static a Z(vv0 vv0Var) {
        return vv0Var.actionBar;
    }

    public static void a0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i;
        if (textView != null) {
            i = textView.getPaint().getFontMetricsInt().descent;
        } else {
            i = 0;
        }
        LinearLayout.LayoutParams r = n6f.r(-2, -2, 1);
        r.topMargin = (Math.round(bm.O(f)) - i) - (-textView2.getPaint().getFontMetricsInt().ascent);
        linearLayout.addView(textView2, r);
    }

    public static e c0(e eVar) {
        if (!(eVar instanceof zv1)) {
            return eVar;
        }
        Bundle arguments = eVar.getArguments();
        if (arguments != null) {
            long j = arguments.getLong("user_id", 0L);
            if (j != 777000 && j != 489000) {
                return eVar;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && !sharedInstance.isHangingUp() && sharedInstance.getCallState() != 15) {
                return new vv0((Bundle) null);
            }
            return eVar;
        }
        return eVar;
    }

    public final TextView b0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(p0c.A6));
        if (z) {
            textView.setTypeface(bm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(bm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231248);
                a aVar = this.actionBar;
                e87 e87Var = (e87) this.b;
                if (e87Var.a) {
                    i = 2131743913;
                } else {
                    i = 2131748304;
                }
                aVar.setTitle(wi6.M0(i, null));
                t7 a = this.actionBar.w().a(0, 2131232516);
                a.N();
                a.I = new y20(this, (byte) 16);
                a.setSearchFieldHint(wi6.M0(2131745426, null));
                a.setVisibility(8);
                e eVar = e87Var.g;
                if (e87Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    e87Var.m = frameLayout;
                    r1c.h(p0c.U6, eVar.getResourceProvider(), frameLayout);
                    po4 b = e87Var.b();
                    e87Var.q = b;
                    e87Var.m.addView(b, -1, -1);
                    teb c = e87Var.c();
                    e87Var.o = c;
                    e87Var.m.addView(c, -1, -1);
                    teb a2 = e87Var.a();
                    e87Var.n = a2;
                    e87Var.m.addView(a2, n6f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    cc6 cc6Var = new cc6();
                    bi9 bi9Var = new bi9(eVar.getParentActivity(), null);
                    e87Var.p = bi9Var;
                    bi9Var.setAdapter(e87Var.f);
                    e87Var.p.z1();
                    e87Var.p.setLayoutManager(cc6Var);
                    e87Var.p.setOnItemClickListener(new wk4(e87Var, (byte) 12));
                    e87Var.p.setOnScrollListener(e87Var.D);
                    r1c.J(e87Var.p, p0c.c6, eVar.getResourceProvider());
                    e87Var.m.addView(e87Var.p, -1, -1);
                    qe3 qe3Var = new qe3();
                    qe3Var.n(350L);
                    qe3Var.o(a73.h);
                    qe3Var.C = false;
                    qe3Var.m = false;
                    e87Var.p.setItemAnimator(qe3Var);
                }
                FrameLayout frameLayout2 = e87Var.m;
                a aVar2 = this.actionBar;
                bi9 bi9Var2 = e87Var.p;
                aVar2.getClass();
                aVar2.I(bi9Var2, p0c.U6, p0c.m8);
                e87Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new b64(getParentActivity().getWindow(), new d0a((byte) 25));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                k9a k9aVar = new k9a(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new l9a(context), n6f.r(72, 80, 1));
                TextView b0 = b0(20, context, true);
                b0.setText(wi6.M0(2131745268, null));
                a0(linearLayout, null, b0, 41.8f);
                TextView b02 = b0(14, context, false);
                b02.setText(wi6.M0(2131745269, null));
                a0(linearLayout, b0, b02, 36.0f);
                TextView b03 = b0(14, context, false);
                b03.setText(wi6.M0(2131745271, null));
                a0(linearLayout, b02, b03, 35.0f);
                TextView b04 = b0(14, context, false);
                b04.setText(wi6.M0(2131745267, null));
                a0(linearLayout, b03, b04, 35.0f);
                TextView b05 = b0(14, context, true);
                b05.setText(wi6.M0(2131745270, null));
                a0(linearLayout, b04, b05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, n6f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                k9aVar.addView(frameLayout3, n6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                l61 l61Var = new l61(getResourceProvider(), context, true);
                l61Var.f();
                l61Var.i(wi6.M0(2131745272, null), false, true);
                l61Var.setOnClickListener(new aw8(this, (byte) 24));
                k9aVar.addView(l61Var, n6f.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                gh9 gh9Var = new gh9(k9aVar, (byte) 26);
                WeakHashMap weakHashMap = cvc.a;
                uuc.i(k9aVar, gh9Var);
                this.fragmentView = k9aVar;
                return k9aVar;
            default:
                return super.createView(context);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        switch (this.a) {
            case 11:
                return false;
            default:
                return super.drawEdgeNavigationBar();
        }
    }

    @Override
    public final Context getContext() {
        switch (this.a) {
            case 2:
                return ((kx3) this.b).a.getContext();
            case 8:
                return ((l78) this.b).getContext();
            case 12:
                return ((iea) this.b).b.getContext();
            case 14:
                return ((o6b) this.b).getContext();
            default:
                return super.getContext();
        }
    }

    @Override
    public final int getCurrentAccount() {
        switch (this.a) {
            case 2:
                return this.currentAccount;
            case 3:
            case 6:
            case 7:
            case 9:
            case 11:
            case 13:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((f44) this.b).H.d1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 12:
                return this.currentAccount;
            case 14:
                return this.currentAccount;
        }
    }

    @Override
    public final lw3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return lw3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                l14 l14Var = ((h14) this.b).y;
                Pattern pattern = l14.L1;
                return l14Var.b;
            case 5:
                return ((f44) this.b).H.r;
            case 10:
                return ((yv8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                l14 l14Var = ((h14) this.b).y;
                Pattern pattern = l14.L1;
                return (FrameLayout) l14Var.b;
            case 5:
                return ((f44) this.b).H.r;
            case 10:
                return ((yv8) this.b).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((vw0) this.b).a0;
            case 1:
                return ((e) this.b).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.L1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return bm.X(((l78) this.b).getContext());
            case 9:
                Activity X = bm.X(((vg8) this.b).getContext());
                if (X == null) {
                    return LaunchActivity.L1;
                }
                return X;
            case 10:
                e eVar = ((yv8) this.b).k2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 13:
                xfa xfaVar = (xfa) this.b;
                Activity ownerActivity = xfaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.L1;
                }
                if (ownerActivity == null) {
                    return bm.X(xfaVar.getContext());
                }
                return ownerActivity;
            case 14:
                for (Context context2 = ((o6b) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final k0c getResourceProvider() {
        switch (this.a) {
            case 0:
                return new uv0(((vw0) this.b).e, (byte) 0);
            case 1:
                return new rr5((k0c) new n83());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new uv0(((a78) this.b).H0, (byte) 1);
            case 4:
                l14 l14Var = ((h14) this.b).y;
                Pattern pattern = l14.L1;
                return l14Var.H0;
            case 5:
                return ((f44) this.b).H.a2;
            case 8:
                return ((l78) this.b).j1;
            case 9:
                return new uv0(((vg8) this.b).c0, (byte) 3);
            case 12:
                return ((iea) this.b).b.s;
            case 13:
                return ((xfa) this.b).H0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new jx3(this, ((kx3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        switch (this.a) {
            case 0:
            case 1:
            case 3:
            case 9:
                return false;
            case 11:
                return !p0c.I.o();
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        switch (this.a) {
            case 11:
                return true;
            default:
                return super.isSupportEdgeToEdge();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                o87 o87Var = ((e87) this.b).s;
                if (o87Var != null) {
                    if (!z) {
                        return false;
                    }
                    o87Var.e(false);
                    return false;
                }
                return true;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        switch (this.a) {
            case 11:
                super.onFragmentDestroy();
                b64 b64Var = (b64) this.b;
                if (b64Var != null) {
                    b64Var.g();
                    return;
                }
                return;
            default:
                super.onFragmentDestroy();
                return;
        }
    }

    @Override
    public final void onPause() {
        switch (this.a) {
            case 11:
                super.onPause();
                b64 b64Var = (b64) this.b;
                if (b64Var != null) {
                    b64Var.g();
                    return;
                }
                return;
            default:
                super.onPause();
                return;
        }
    }

    @Override
    public final void onResume() {
        switch (this.a) {
            case 11:
                super.onResume();
                b64 b64Var = (b64) this.b;
                if (b64Var != null) {
                    b64Var.a();
                    return;
                }
                return;
            default:
                super.onResume();
                return;
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((o48) this.b).dismiss();
                    return;
                }
                return;
            default:
                super.onTransitionAnimationEnd(z, z2);
                return;
        }
    }

    @Override
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 1:
                return false;
            case 8:
                e R = LaunchActivity.R();
                if (R == 0) {
                    return false;
                }
                ?? obj = new Object();
                obj.a = true;
                R.showAsSheet(eVar, obj);
                return true;
            case 9:
                qob qobVar = ((vg8) this.b).k0;
                if (qobVar != null) {
                    qobVar.L(eVar);
                }
                return true;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 0:
                dialog.show();
                return dialog;
            case 3:
                dialog.show();
                return dialog;
            case 9:
                qob qobVar = ((vg8) this.b).k0;
                if (qobVar != null) {
                    qobVar.t(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 14:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    public vv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public vv0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    public vv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public vv0(a78 a78Var) {
        super(null);
        this.a = (byte) 3;
        this.b = a78Var;
        this.currentAccount = a78Var.a;
    }

    public vv0(vw0 vw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = vw0Var;
        this.currentAccount = vw0Var.N;
    }
}
