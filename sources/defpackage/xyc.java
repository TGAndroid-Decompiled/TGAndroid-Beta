package defpackage;

import android.media.VolumeProvider;
public final class xyc extends VolumeProvider {
    public final p14 a;

    public xyc(p14 p14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = p14Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        p14 p14Var = this.a;
        ((y55) ((lp3) p14Var.f).d).a.post(new w55(p14Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        p14 p14Var = this.a;
        ((y55) ((lp3) p14Var.f).d).a.post(new w55(p14Var, i, (byte) 0));
    }
}
