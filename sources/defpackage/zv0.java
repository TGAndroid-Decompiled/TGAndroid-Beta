package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.FrameLayout;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zv0 extends e {
    public final byte a;
    public final Object b;

    public zv0(long j) {
        super(null);
        this.a = (byte) 6;
        this.b = new m67(this, this, getLayoutContainer(), j);
    }

    public static a Z(zv0 zv0Var) {
        return zv0Var.actionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        switch (this.a) {
            case 6:
                this.actionBar.setAllowOverlayTitle(true);
                this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 9));
                this.actionBar.setBackButtonImage(2131231246);
                a aVar = this.actionBar;
                m67 m67Var = (m67) this.b;
                if (m67Var.a) {
                    i = 2131744022;
                } else {
                    i = 2131748370;
                }
                aVar.setTitle(kh6.M0(i, null));
                t7 a = this.actionBar.x().a(0, 2131232512);
                a.N();
                a.I = new z20(this, (byte) 16);
                a.setSearchFieldHint(kh6.M0(2131745500, null));
                a.setVisibility(8);
                e eVar = m67Var.g;
                if (m67Var.m == null) {
                    FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
                    m67Var.m = frameLayout;
                    lxb.h(nwb.a7, eVar.getResourceProvider(), frameLayout);
                    bo4 b = m67Var.b();
                    m67Var.q = b;
                    m67Var.m.addView(b, -1, -1);
                    kbb c = m67Var.c();
                    m67Var.o = c;
                    m67Var.m.addView(c, -1, -1);
                    kbb a2 = m67Var.a();
                    m67Var.n = a2;
                    m67Var.m.addView(a2, k1f.c(-1.0f, -1));
                    eVar.getParentActivity();
                    ra6 ra6Var = new ra6();
                    hf9 hf9Var = new hf9(eVar.getParentActivity(), null);
                    m67Var.p = hf9Var;
                    hf9Var.setAdapter(m67Var.f);
                    m67Var.p.y1();
                    m67Var.p.setLayoutManager(ra6Var);
                    m67Var.p.setOnItemClickListener(new lk4(m67Var, (byte) 12));
                    m67Var.p.setOnScrollListener(m67Var.D);
                    lxb.J(m67Var.p, nwb.i6, eVar.getResourceProvider());
                    m67Var.m.addView(m67Var.p, -1, -1);
                    je3 je3Var = new je3();
                    je3Var.n(350L);
                    je3Var.o(t63.h);
                    je3Var.C = false;
                    je3Var.m = false;
                    m67Var.p.setItemAnimator(je3Var);
                }
                FrameLayout frameLayout2 = m67Var.m;
                a aVar2 = this.actionBar;
                hf9 hf9Var2 = m67Var.p;
                aVar2.getClass();
                aVar2.J(hf9Var2, nwb.a7, nwb.s8);
                m67Var.e();
                this.fragmentView = frameLayout2;
                return frameLayout2;
            case 7:
                this.hasOwnBackground = true;
                this.actionBar.setAddToContainer(false);
                View view = new View(context);
                view.setBackgroundColor(0);
                return view;
            default:
                return super.createView(context);
        }
    }

    @Override
    public final Context getContext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                return ((uw3) obj).a.getContext();
            case 8:
                return ((y48) obj).getContext();
            case 11:
                return ((jba) obj).b.getContext();
            case 13:
                return ((h3b) obj).getContext();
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
            case 12:
            default:
                return super.getCurrentAccount();
            case 4:
                return this.currentAccount;
            case 5:
                return ((s34) this.b).H.d1;
            case 8:
                return this.currentAccount;
            case 10:
                return this.currentAccount;
            case 11:
                return this.currentAccount;
            case 13:
                return this.currentAccount;
        }
    }

    @Override
    public final View getFragmentView() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                y04 y04Var = ((u04) obj).y;
                Pattern pattern = y04.L1;
                return y04Var.b;
            case 5:
                return ((s34) obj).H.r;
            case 10:
                return ((lt8) obj).b;
            default:
                return super.getFragmentView();
        }
    }

    @Override
    public final FrameLayout getLayoutContainer() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                y04 y04Var = ((u04) obj).y;
                Pattern pattern = y04.L1;
                return (FrameLayout) y04Var.b;
            case 5:
                return ((s34) obj).H.r;
            case 10:
                return ((lt8) obj).D2;
            default:
                return super.getLayoutContainer();
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((zw0) obj).a0;
            case 1:
                return ((e) obj).getParentActivity();
            case 2:
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
                return null;
            case 3:
                return LaunchActivity.H1;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            default:
                return super.getParentActivity();
            case 8:
                return bm.X(((y48) obj).getContext());
            case 9:
                Activity X = bm.X(((ie8) obj).getContext());
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            case 10:
                e eVar = ((lt8) obj).k2;
                if (eVar == null) {
                    return null;
                }
                return eVar.getParentActivity();
            case 12:
                yca ycaVar = (yca) obj;
                Activity ownerActivity = ycaVar.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = LaunchActivity.H1;
                }
                if (ownerActivity == null) {
                    return bm.X(ycaVar.getContext());
                }
                return ownerActivity;
            case 13:
                for (Context context2 = ((h3b) obj).getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        return (Activity) context2;
                    }
                }
                return null;
        }
    }

    @Override
    public final iwb getResourceProvider() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new yv0(((zw0) obj).e, (byte) 0);
            case 1:
                return new hq5((iwb) new g83());
            case 2:
            case 6:
            case 7:
            case 10:
            default:
                return super.getResourceProvider();
            case 3:
                return new yv0(((m48) obj).H0, (byte) 1);
            case 4:
                y04 y04Var = ((u04) obj).y;
                Pattern pattern = y04.L1;
                return y04Var.H0;
            case 5:
                return ((s34) obj).H.a2;
            case 8:
                return ((y48) obj).g1;
            case 9:
                return new yv0(((ie8) obj).b0, (byte) 3);
            case 11:
                return ((jba) obj).b.s;
            case 12:
                return ((yca) obj).H0;
        }
    }

    @Override
    public final Dialog getVisibleDialog() {
        switch (this.a) {
            case 2:
                return new tw3(this, ((uw3) this.b).a.getContext());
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
            default:
                return super.isLightStatusBar();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        switch (this.a) {
            case 6:
                w67 w67Var = ((m67) this.b).s;
                if (w67Var != null) {
                    if (!z) {
                        return false;
                    }
                    w67Var.e(false);
                    return false;
                }
                return true;
            default:
                return super.onBackPressed(z);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        switch (this.a) {
            case 7:
                if (z && z2) {
                    ((d28) this.b).dismiss();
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
                e Q = LaunchActivity.Q();
                if (Q == 0) {
                    return false;
                }
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(eVar, obj);
                return true;
            case 9:
                zkb zkbVar = ((ie8) this.b).j0;
                if (zkbVar != null) {
                    zkbVar.L(eVar);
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
                zkb zkbVar = ((ie8) this.b).j0;
                if (zkbVar != null) {
                    zkbVar.u(dialog);
                } else if (dialog != null) {
                    dialog.show();
                }
                return dialog;
            case 10:
                dialog.show();
                return dialog;
            case 13:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }

    public zv0(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }

    public zv0(e eVar) {
        super(null);
        this.a = (byte) 1;
        this.b = eVar;
    }

    public zv0(m48 m48Var) {
        super(null);
        this.a = (byte) 3;
        this.b = m48Var;
        this.currentAccount = m48Var.a;
    }

    public zv0(zw0 zw0Var) {
        super(null);
        this.a = (byte) 0;
        this.b = zw0Var;
        this.currentAccount = zw0Var.N;
    }
}
