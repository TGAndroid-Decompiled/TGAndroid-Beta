package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class zde extends we4 {
    public final byte X;
    public final Object Y;

    public zde() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final v5b B1(int i) {
        switch (this.X) {
            case 2:
                v5b v5bVar = (v5b) this.Y;
                v5bVar.b = 100.0f;
                v5bVar.a = 100.0f;
                return v5bVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(vl2 vl2Var, mp9 mp9Var, View view, v4 v4Var) {
        kb5 kb5Var;
        switch (this.X) {
            case 2:
                super.S(vl2Var, mp9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    kb5Var = new kb5(collectionItemInfo);
                } else {
                    kb5Var = null;
                }
                if (kb5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) kb5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(vl2Var, mp9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(mp9 mp9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((cee) obj).l3) {
                    return an.q.y;
                }
                return super.V0(mp9Var);
            case 1:
                if (((cee) obj).l3) {
                    return an.q.y;
                }
                return super.V0(mp9Var);
            default:
                return super.V0(mp9Var);
        }
    }

    @Override
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(mp9Var, iArr);
                iArr[1] = Math.max(iArr[1], w1b.a(1) << 1);
                return;
            default:
                super.y0(mp9Var, iArr);
                return;
        }
    }

    @Override
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    public zde(cee ceeVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = ceeVar;
    }
}
