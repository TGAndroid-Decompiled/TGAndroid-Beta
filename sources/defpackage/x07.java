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
public final class x07 implements View.OnClickListener {
    public final byte a;
    public final c17 b;

    public x07(c17 c17Var, byte b) {
        this.a = b;
        this.b = c17Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        c17 c17Var = this.b;
        switch (b) {
            case 0:
                Context context = c17Var.s;
                AccessibilityManager accessibilityManager = c17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        vt4 vt4Var = c17Var.j0;
                        if (vt4Var != null && (playbackStateCompat = c17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    vt4Var.M().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    vt4Var.M().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                vt4Var.M().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(x07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        c17Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (c17Var.r.g()) {
                    l27 l27Var = c17Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    l27Var.getClass();
                    l27.j(i2);
                }
                c17Var.dismiss();
                return;
            case 1:
                c17Var.dismiss();
                return;
            case 2:
                vt4 vt4Var2 = c17Var.j0;
                if (vt4Var2 != null && (sessionActivity = ((a) vt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        c17Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = c17Var.v0;
                c17Var.v0 = !z;
                if (!z) {
                    c17Var.V.setVisibility(0);
                }
                if (c17Var.v0) {
                    interpolator = c17Var.C0;
                } else {
                    interpolator = c17Var.D0;
                }
                c17Var.B0 = interpolator;
                c17Var.t(true);
                return;
        }
    }
}
