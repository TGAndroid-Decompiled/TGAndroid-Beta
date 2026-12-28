package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class w86 implements OnBackAnimationCallback {
    public boolean b;
    public boolean e;
    public final LaunchActivity f;
    public final cp a = new cp((int[]) null);
    public boolean c = false;
    public boolean d = false;

    public w86(LaunchActivity launchActivity) {
        this.f = launchActivity;
    }

    public final void onBackCancelled() {
        ActionBarLayout actionBarLayout;
        this.c = false;
        this.d = false;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        if (!nm.S1() && (actionBarLayout = this.f.s0) != null && actionBarLayout.m1) {
            actionBarLayout.m1 = false;
            actionBarLayout.d(true);
        }
    }

    public final void onBackInvoked() {
        this.d = true;
        if (this.b) {
            this.a.e();
            this.b = false;
        }
        boolean S1 = nm.S1();
        LaunchActivity launchActivity = this.f;
        if (S1) {
            launchActivity.onBackPressed();
        } else if (!launchActivity.e0(true)) {
        } else {
            ActionBarLayout actionBarLayout = launchActivity.s0;
            if (actionBarLayout != null) {
                if (!actionBarLayout.m1) {
                    actionBarLayout.F();
                    return;
                }
                actionBarLayout.m1 = false;
                actionBarLayout.d(false);
                return;
            }
            launchActivity.onBackPressed();
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        if (!this.c || !this.d) {
            float progress = backEvent.getProgress();
            boolean z = this.e;
            LaunchActivity launchActivity = this.f;
            boolean z2 = false;
            if (!z && progress > 0.015f) {
                this.e = true;
                if (!nm.S1() && launchActivity.e0(false) && (actionBarLayout2 = launchActivity.s0) != null && actionBarLayout2.G(backEvent.getTouchX(), backEvent.getTouchY()) && !this.b) {
                    this.a.d();
                    this.b = true;
                }
            }
            float max = Math.max(0.0f, progress - 0.015f) / 0.985f;
            if (!nm.S1() && (actionBarLayout = launchActivity.s0) != null && actionBarLayout.m1) {
                float interpolation = h63.l.getInterpolation(max) * nm.M(56.0f);
                if (max > 0.0f) {
                    z2 = true;
                }
                actionBarLayout.o1 = z2;
                actionBarLayout.s.setTranslationX(interpolation);
                actionBarLayout.setInnerTranslationX(interpolation);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        this.c = true;
        this.d = false;
        this.e = false;
    }
}
