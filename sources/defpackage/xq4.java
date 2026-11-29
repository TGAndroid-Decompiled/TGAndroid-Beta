package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;
public final class xq4 extends t49 {
    public boolean r;
    public boolean s;
    public final wq4 w;
    public final wq4 x;
    public final FragmentContextView y;

    public xq4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        this.w = new Runnable(this) {
            public final xq4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                xq4 xq4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = xq4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            q49 q49Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (q49Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                q49 q49Var2 = fragmentContextView2.E;
                                if (z) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            brb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = xq4Var.y;
                        if (xq4Var.r && VoIPService.getSharedInstance() != null) {
                            xq4Var.r = false;
                            xq4Var.s = true;
                            fragmentContextView3.P = false;
                            hm.d3(xq4Var.w, 90L);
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
            public final xq4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                int i;
                byte b = r2;
                xq4 xq4Var = this.b;
                switch (b) {
                    case 0:
                        FragmentContextView fragmentContextView2 = xq4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            q49 q49Var = fragmentContextView2.E;
                            if (fragmentContextView2.P) {
                                i = 15;
                            } else {
                                i = 29;
                            }
                            if (q49Var.K(i)) {
                                boolean z = fragmentContextView2.P;
                                q49 q49Var2 = fragmentContextView2.E;
                                if (z) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            brb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            return;
                        }
                        return;
                    default:
                        FragmentContextView fragmentContextView3 = xq4Var.y;
                        if (xq4Var.r && VoIPService.getSharedInstance() != null) {
                            xq4Var.r = false;
                            xq4Var.s = true;
                            fragmentContextView3.P = false;
                            hm.d3(xq4Var.w, 90L);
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
            i = 2131742850;
        } else {
            i = 2131742913;
        }
        accessibilityNodeInfo.setText(nd6.M0(i, null));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        wq4 wq4Var = this.w;
        wq4 wq4Var2 = this.x;
        if (sharedInstance == null) {
            hm.r(wq4Var2);
            hm.r(wq4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            hm.d3(wq4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(wq4Var);
            if (this.r) {
                hm.r(wq4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.K(15)) {
                    boolean z = fragmentContextView.P;
                    q49 q49Var = fragmentContextView.E;
                    if (z) {
                        q49Var.H(0);
                    } else {
                        q49Var.H(14);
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
                brb.E0().c(true);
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
