package defpackage;

import android.widget.SeekBar;
public final class wy6 implements SeekBar.OnSeekBarChangeListener {
    public final fw3 a = new fw3(this, (byte) 29);
    public final yy6 b;

    public wy6(yy6 yy6Var) {
        this.b = yy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = yy6.G0;
            ((g07) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        yy6 yy6Var = this.b;
        if (yy6Var.d0 != null) {
            yy6Var.b0.removeCallbacks(this.a);
        }
        yy6Var.d0 = (g07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
