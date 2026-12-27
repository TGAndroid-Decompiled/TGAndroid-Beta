package defpackage;

import android.media.VolumeProvider;
public final class zue extends VolumeProvider {
    public final l54 a;

    public zue(l54 l54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = l54Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        l54 l54Var = this.a;
        ((pb5) ((t63) l54Var.f).d).a.post(new nb5(l54Var, i, (byte) 0));
    }
}
