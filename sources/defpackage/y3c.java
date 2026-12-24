package defpackage;

import android.graphics.Canvas;
public final class y3c extends eg2 {
    @Override
    public final void L3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3) {
        yxa.y();
        try {
            M3(fi7Var, ai7Var, z, z2, z3, false);
        } finally {
            yxa.x();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        yxa.y();
        try {
            super.draw(canvas);
        } finally {
            yxa.x();
        }
    }

    @Override
    public final int getParentWidth() {
        return j19.E(128.0f, cn.q.x, 2);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yxa.y();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            yxa.x();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yxa.y();
        try {
            super.onMeasure(i, i2);
        } finally {
            yxa.x();
        }
    }

    @Override
    public final void v4() {
    }
}
