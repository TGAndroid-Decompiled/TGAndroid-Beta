package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class ws4 extends x89 {
    public boolean r;
    public boolean s;
    public final vs4 w;
    public final vs4 x;
    public final FragmentContextView y;

    public ws4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final ws4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ws4 ws4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ws4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            u89 u89Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (u89Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                u89 u89Var2 = fragmentContextView2.E;
                                if (z) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            lvb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ws4Var.y;
                        if (ws4Var.r && VoIPService.getSharedInstance() != null) {
                            ws4Var.r = false;
                            ws4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(ws4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
        this.x = new Runnable(this) {
            public final ws4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                ws4 ws4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ws4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            u89 u89Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (u89Var.L(i)) {
                                boolean z = fragmentContextView2.P;
                                u89 u89Var2 = fragmentContextView2.E;
                                if (z) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            lvb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = ws4Var.y;
                        if (ws4Var.r && VoIPService.getSharedInstance() != null) {
                            ws4Var.r = false;
                            ws4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(ws4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        if (this.y.P) {
            i = 2131742823;
        } else {
            i = 2131742886;
        }
        accessibilityNodeInfo.setText(ag6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        vs4 vs4Var = this.w;
        vs4 vs4Var2 = this.x;
        if (sharedInstance == null) {
            pl.r(vs4Var2);
            pl.r(vs4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            pl.f3(vs4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(vs4Var);
            if (this.r) {
                pl.r(vs4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    u89 u89Var = fragmentContextView.E;
                    if (z) {
                        u89Var.I(0);
                    } else {
                        u89Var.I(14);
                    }
                }
                fragmentContextView.y.d();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        fragmentContextView.y.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.s = false;
                lvb.E0().c(true);
                fragmentContextView.a.h(true);
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
