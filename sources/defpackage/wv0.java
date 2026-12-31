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
public final class wv0 extends e {
    public final byte a;
    public Object b;

    public wv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new i47(this, this, getLayoutContainer(), j);
    }

    public static a e0(wv0 wv0Var) {
        return wv0Var.actionBar;
    }

    public static void f0(LinearLayout linearLayout, TextView textView, TextView textView2, float f) {
        int i;
        if (textView != null) {
            i = textView.getPaint().getFontMetricsInt().descent;
        } else {
            i = 0;
        }
        LinearLayout.LayoutParams r = g2i.r(-2, -2, 1);
        r.topMargin = (Math.round(pm.O(f)) - i) - (-textView2.getPaint().getFontMetricsInt().ascent);
        linearLayout.addView(textView2, r);
    }

    public static e j0(e eVar) {
        if (!(eVar instanceof wu1)) {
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
                return new wv0((Bundle) null);
            }
            return eVar;
        }
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 10));
                this.actionBar.setBackButtonImage(2131231249);
                a aVar = this.actionBar;
                i47 i47Var = (i47) this.b;
                if (i47Var.a) {
                    i = 2131743849;
                } else {
                    i = 2131748241;
                }
                aVar.setTitle(rf6.M0(i, null));
                t7 a = this.actionBar.y().a(0, 2131232517);
                a.O();
                a.L = new n30(this, (byte) 16);
                a.setSearchFieldHint(rf6.M0(2131745365, null));
                a.setVisibility(8);
                e eVar = i47Var.g;
                if (i47Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    i47Var.m = frameLayout;
                    bwe.h(ave.U6, eVar.getResourceProvider(), frameLayout);
                    zm4 b = i47Var.b();
                    i47Var.q = b;
                    i47Var.m.addView(b, -1, -1);
                    r5b c = i47Var.c();
                    i47Var.o = c;
                    i47Var.m.addView(c, -1, -1);
                    r5b a2 = i47Var.a();
                    i47Var.n = a2;
                    i47Var.m.addView(a2, g2i.c(-1.0f, -1));
                    eVar.getParentActivity();
                    l86 l86Var = new l86();
                    rb9 rb9Var = new rb9(eVar.getParentActivity(), null);
                    i47Var.p = rb9Var;
                    rb9Var.setAdapter(i47Var.f);
                    i47Var.p.z1();
                    i47Var.p.setLayoutManager(l86Var);
                    i47Var.p.setOnItemClickListener(new si4(i47Var, (byte) 13));
                    i47Var.p.setOnScrollListener(i47Var.D);
                    bwe.J(i47Var.p, ave.c6, eVar.getResourceProvider());
                    i47Var.m.addView(i47Var.p, -1, -1);
                    ad3 ad3Var = new ad3();
                    ad3Var.n(350L);
                    ad3Var.o(t43.h);
                    ad3Var.C = false;
                    ad3Var.m = false;
                    i47Var.p.setItemAnimator(ad3Var);
                }
                FrameLayout frameLayout2 = i47Var.m;
                a aVar2 = this.actionBar;
                rb9 rb9Var2 = i47Var.p;
                aVar2.getClass();
                aVar2.J(rb9Var2, ave.U6, ave.m8);
                i47Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            case 11:
                this.b = new k44(getParentActivity().getWindow(), new gp9((byte) 29));
                this.actionBar.setAddToContainer(false);
                this.hasOwnBackground = true;
                o2a o2aVar = new o2a(context, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                linearLayout.addView(new p2a(context), g2i.r(72, 80, 1));
                TextView i0 = i0(20, context, true);
                i0.setText(rf6.M0(2131745207, null));
                f0(linearLayout, null, i0, 41.8f);
                TextView i02 = i0(14, context, false);
                i02.setText(rf6.M0(2131745208, null));
                f0(linearLayout, i0, i02, 36.0f);
                TextView i03 = i0(14, context, false);
                i03.setText(rf6.M0(2131745210, null));
                f0(linearLayout, i02, i03, 35.0f);
                TextView i04 = i0(14, context, false);
                i04.setText(rf6.M0(2131745206, null));
                f0(linearLayout, i03, i04, 35.0f);
                TextView i05 = i0(14, context, true);
                i05.setText(rf6.M0(2131745209, null));
                f0(linearLayout, i04, i05, 35.0f);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.addView(linearLayout, g2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
                o2aVar.addView(frameLayout3, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 64.0f));
                k61 k61Var = new k61(getResourceProvider(), context, true);
                k61Var.f();
                k61Var.i(rf6.M0(2131745211, null), false, true);
                k61Var.setOnClickListener(new bo8(this, (byte) 26));
                o2aVar.addView(k61Var, g2i.d(-1, 48.0f, 80, 22.0f, 0.0f, 22.0f, 16.0f));
                uv9 uv9Var = new uv9(o2aVar, (byte) 3);
                WeakHashMap weakHashMap = fqf.a;
                xpf.i(o2aVar, uv9Var);
                this.fragmentView = o2aVar;
                return o2aVar;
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
                return ((gw3) this.b).a.getContext();
            case 8:
                return ((g38) this.b).getContext();
            case 12:
                return ((u7a) ((xc9) this.b).c).getContext();
            case 14:
                return ((zxa) this.b).getContext();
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
                return ((s24) this.b).K.g1;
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
    public final jv3 getEdgeToEdgeSupportMode() {
        switch (this.a) {
            case 11:
                return jv3.c;
            default:
                return super.getEdgeToEdgeSupportMode();
        }
    }

    @Override
    public final View getFragmentView() {
        switch (this.a) {
            case 4:
                l04 l04Var = ((h04) this.b).y;
                Pattern pattern = l04.O1;
                return l04Var.b;
            case 5:
                return ((s24) this.b).K.r;
            case 10:
                return ((sq8) this.b).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        switch (this.a) {
            case 4:
                l04 l04Var = ((h04) this.b).y;
                Pattern pattern = l04.O1;
                return (FrameLayout) l04Var.b;
            case 5:
                return ((s24) this.b).K.r;
            case 10:
                return ((sq8) this.b).G2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                return ((ww0) this.b).d0;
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
                return LaunchActivity.N1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            default:
                return super.getParentActivity();
            case 8:
                return pm.X(((g38) this.b).getContext());
            case 9:
                Activity X = pm.X(((xb8) this.b).getContext());
                if (X == null) {
                    return LaunchActivity.N1;
                }
                return X;
            case 10:
                e eVar = ((sq8) this.b).n2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 13:
                t8a t8aVar = (t8a) this.b;
                Activity ownerActivity = t8aVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.N1;
                }
                if (ownerActivity == null) {
                    return pm.X(t8aVar.getContext());
                }
                return ownerActivity;
            case 14:
                for (Context context2 = ((zxa) this.b).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final wue getResourceProvider() {
        switch (this.a) {
            case 0:
                return new vv0(((ww0) this.b).e, (byte) 0);
            case 1:
                return new do5((wue) new j63());
            case 2:
            case 6:
            case 7:
            case 10:
            case 11:
            default:
                return super.getResourceProvider();
            case 3:
                return new vv0(((w28) this.b).K0, (byte) 1);
            case 4:
                l04 l04Var = ((h04) this.b).y;
                Pattern pattern = l04.O1;
                return l04Var.K0;
            case 5:
                return ((s24) this.b).K.d2;
            case 8:
                return ((g38) this.b).m1;
            case 9:
                return new vv0(((xb8) this.b).f0, (byte) 3);
            case 12:
                return ((u7a) ((xc9) this.b).c).s;
            case 13:
                return ((t8a) this.b).K0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new fw3(this, ((gw3) this.b).a.getContext());
            default:
                return super.getVisibleDialog();
        }
    }

    public final TextView i0(int i, Context context, boolean z) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, i);
        textView.setTextColor(getThemedColor(ave.A6));
        if (z) {
            textView.setTypeface(pm.o());
        }
        textView.setGravity(1);
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing(pm.M(19.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent), 1.0f);
        return textView;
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
                return !ave.I.o();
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
                r47 r47Var = ((i47) this.b).s;
                if (r47Var != null) {
                    if (!z) {
                        return false;
                    }
                    r47Var.e(false);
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
                k44 k44Var = (k44) this.b;
                if (k44Var != null) {
                    k44Var.g();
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
                k44 k44Var = (k44) this.b;
                if (k44Var != null) {
                    k44Var.g();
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
                k44 k44Var = (k44) this.b;
                if (k44Var != null) {
                    k44Var.a();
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
                    ((n08) this.b).dismiss();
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
                efb efbVar = ((xb8) this.b).n0;
                if (efbVar != null) {
                    efbVar.L(eVar);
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
                efb efbVar = ((xb8) this.b).n0;
                if (efbVar != null) {
                    efbVar.t(dialog);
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

    public wv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public wv0(Bundle bundle) {
        super(bundle);
        this.a = (byte) 11;
    }

    public wv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public wv0(w28 w28Var) {
        super(null);
        this.a = (byte) 3;
        this.b = w28Var;
        this.currentAccount = w28Var.a;
    }

    public wv0(ww0 ww0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = ww0Var;
        this.currentAccount = ww0Var.Q;
    }
}
