package defpackage;

import android.widget.SeekBar;
public final class xw6 implements SeekBar.OnSeekBarChangeListener {
    public final e14 a = new e14(this, (byte) 27);
    public final zw6 b;

    public xw6(zw6 zw6Var) {
        this.b = zw6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = zw6.G0;
            ((gy6) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        zw6 zw6Var = this.b;
        if (zw6Var.d0 != null) {
            zw6Var.b0.removeCallbacks(this.a);
        }
        zw6Var.d0 = (gy6) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
