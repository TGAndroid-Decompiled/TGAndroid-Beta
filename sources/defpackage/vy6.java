package defpackage;

import android.widget.SeekBar;
public final class vy6 implements SeekBar.OnSeekBarChangeListener {
    public final fw3 a = new fw3(this, (byte) 29);
    public final xy6 b;

    public vy6(xy6 xy6Var) {
        this.b = xy6Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = xy6.G0;
            ((f07) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        xy6 xy6Var = this.b;
        if (xy6Var.d0 != null) {
            xy6Var.b0.removeCallbacks(this.a);
        }
        xy6Var.d0 = (f07) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.b0.postDelayed(this.a, 500L);
    }
}
