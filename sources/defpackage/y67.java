package defpackage;

import android.widget.SeekBar;
public final class y67 implements SeekBar.OnSeekBarChangeListener {
    public final rz3 a = new rz3(this, (byte) 28);
    public final a77 b;

    public y67(a77 a77Var) {
        this.b = a77Var;
    }

    @Override
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            short s = a77.J0;
            ((h87) seekBar.getTag()).j(i);
        }
    }

    @Override
    public final void onStartTrackingTouch(SeekBar seekBar) {
        a77 a77Var = this.b;
        if (a77Var.g0 != null) {
            a77Var.e0.removeCallbacks(this.a);
        }
        a77Var.g0 = (h87) seekBar.getTag();
    }

    @Override
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.b.e0.postDelayed(this.a, 500L);
    }
}
