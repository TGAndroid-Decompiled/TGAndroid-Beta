package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
public final class zx6 implements View.OnClickListener {
    public final byte a;
    public final ey6 b;

    public zx6(ey6 ey6Var, byte b) {
        this.a = b;
        this.b = ey6Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        ey6 ey6Var = this.b;
        switch (b) {
            case 0:
                Context context = ey6Var.s;
                AccessibilityManager accessibilityManager = ey6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        zo4 zo4Var = ey6Var.j0;
                        if (zo4Var != null && (playbackStateCompat = ey6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    zo4Var.a0().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    zo4Var.a0().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                zo4Var.a0().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(zx6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        ey6Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (ey6Var.r.g()) {
                    oz6 oz6Var = ey6Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    oz6Var.getClass();
                    oz6.j(i2);
                }
                ey6Var.dismiss();
                return;
            case 1:
                ey6Var.dismiss();
                return;
            case 2:
                zo4 zo4Var2 = ey6Var.j0;
                if (zo4Var2 != null && (sessionActivity = ((a) zo4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        ey6Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = ey6Var.v0;
                ey6Var.v0 = !z;
                if (!z) {
                    ey6Var.V.setVisibility(0);
                }
                if (ey6Var.v0) {
                    interpolator = ey6Var.C0;
                } else {
                    interpolator = ey6Var.D0;
                }
                ey6Var.B0 = interpolator;
                ey6Var.t(true);
                return;
        }
    }
}
