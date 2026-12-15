package defpackage;

import android.content.Context;
public final class yra extends yd2 {
    public final byte je = 1;

    public yra(Context context, int i) {
        super(context, i);
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.je) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.je;
        return false;
    }

    public yra(Context context, int i, boolean z, v37 v37Var, yxb yxbVar) {
        super(context, i, z, v37Var, yxbVar);
    }
}
