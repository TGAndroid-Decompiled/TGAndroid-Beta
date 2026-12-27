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
public final class z77 implements View.OnClickListener {
    public final byte a;
    public final e87 b;

    public z77(e87 e87Var, byte b) {
        this.a = b;
        this.b = e87Var;
    }

    @Override
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        Interpolator interpolator;
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        e87 e87Var = this.b;
        switch (b) {
            case 0:
                Context context = e87Var.s;
                AccessibilityManager accessibilityManager = e87Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id == 2131296555) {
                        ti4 ti4Var = e87Var.m0;
                        if (ti4Var != null && (playbackStateCompat = e87Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    ti4Var.o().a.pause();
                                    i = 2131689658;
                                } else if ((j & 1) != 0) {
                                    ti4Var.o().a.stop();
                                    i = 2131689660;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                ti4Var.o().a.play();
                                i = 2131689659;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(z77.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (id == 2131296553) {
                        e87Var.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                if (e87Var.r.g()) {
                    n97 n97Var = e87Var.h;
                    if (id == 16908313) {
                        i2 = 2;
                    }
                    n97Var.getClass();
                    n97.j(i2);
                }
                e87Var.dismiss();
                return;
            case 1:
                e87Var.dismiss();
                return;
            case 2:
                ti4 ti4Var2 = e87Var.m0;
                if (ti4Var2 != null && (sessionActivity = ((a) ti4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        e87Var.dismiss();
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                return;
            default:
                boolean z = e87Var.y0;
                e87Var.y0 = !z;
                if (!z) {
                    e87Var.Y.setVisibility(0);
                }
                if (e87Var.y0) {
                    interpolator = e87Var.F0;
                } else {
                    interpolator = e87Var.G0;
                }
                e87Var.E0 = interpolator;
                e87Var.t(true);
                return;
        }
    }
}
