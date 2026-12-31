package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class w10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final i10 d;
    public final boolean e;
    public final Object f;

    public w10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, i10 i10Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = i10Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new v10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(i10Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w10) {
                w10 w10Var = (w10) obj;
                if (this.a == w10Var.a && this.e == w10Var.e && Objects.equals(this.b, w10Var.b) && this.c.equals(w10Var.c) && Objects.equals(this.d, w10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
