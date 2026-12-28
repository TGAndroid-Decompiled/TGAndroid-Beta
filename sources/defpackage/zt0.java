package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class zt0 extends od2 {
    public final byte Ke;

    public zt0(Context context, int i, boolean z, w37 w37Var, wie wieVar) {
        super(context, i, z, w37Var, wieVar);
        this.Ke = (byte) 1;
    }

    @Override
    public final boolean K2() {
        switch (this.Ke) {
            case 0:
                return false;
            default:
                return super.K2();
        }
    }

    @Override
    public final void M3(xa7 xa7Var, ra7 ra7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ke) {
            case 2:
                fna.y();
                try {
                    N3(xa7Var, ra7Var, z, z2, z3, false);
                    return;
                } finally {
                }
            case 3:
                fna.y();
                try {
                    N3(xa7Var, ra7Var, z, z2, z3, false);
                    return;
                } finally {
                }
            default:
                super.M3(xa7Var, ra7Var, z, z2, z3);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.Ke) {
            case 2:
                fna.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            case 3:
                fna.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Ke) {
            case 2:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = nm.M(24.0f);
                } else {
                    i = nm.q.x;
                    M = nm.M(24.0f);
                }
                return i - M;
            case 3:
                return vs8.E(128.0f, nm.q.x, 2);
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        switch (this.Ke) {
            case 1:
            case 2:
            case 3:
                return false;
            default:
                return super.isPressed();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ke) {
            case 2:
                fna.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            case 3:
                fna.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Ke) {
            case 2:
                fna.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            case 3:
                fna.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void w4() {
        switch (this.Ke) {
            case 3:
                return;
            default:
                super.w4();
                return;
        }
    }

    public zt0(Context context, int i, byte b) {
        super(context, i);
        this.Ke = b;
    }

    private final void A4() {
    }
}
