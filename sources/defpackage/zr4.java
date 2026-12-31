package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class zr4 extends d79 {
    public boolean r;
    public boolean s;
    public final yr4 w;
    public final yr4 x;
    public final FragmentContextView y;

    public zr4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final zr4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                zr4 zr4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = zr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            a79 a79Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (a79Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                a79 a79Var2 = fragmentContextView2.H;
                                if (z) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ave.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = zr4Var.y;
                        if (zr4Var.r && VoIPService.getSharedInstance() != null) {
                            zr4Var.r = false;
                            zr4Var.s = true;
                            fragmentContextView3.S = false;
                            pm.i3(zr4Var.w, 90L);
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
            public final zr4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                zr4 zr4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = zr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            a79 a79Var = fragmentContextView2.H;
                            if (fragmentContextView2.S) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (a79Var.L(i)) {
                                boolean z = fragmentContextView2.S;
                                a79 a79Var2 = fragmentContextView2.H;
                                if (z) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ave.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = zr4Var.y;
                        if (zr4Var.r && VoIPService.getSharedInstance() != null) {
                            zr4Var.r = false;
                            zr4Var.s = true;
                            fragmentContextView3.S = false;
                            pm.i3(zr4Var.w, 90L);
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
        if (this.y.S) {
            i = 2131742638;
        } else {
            i = 2131742701;
        }
        accessibilityNodeInfo.setText(rf6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yr4 yr4Var = this.w;
        yr4 yr4Var2 = this.x;
        if (sharedInstance == null) {
            pm.r(yr4Var2);
            pm.r(yr4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            pm.i3(yr4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pm.r(yr4Var);
            if (this.r) {
                pm.r(yr4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    a79 a79Var = fragmentContextView.H;
                    if (z) {
                        a79Var.I(0);
                    } else {
                        a79Var.I(14);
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
                ave.E0().c(true);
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
