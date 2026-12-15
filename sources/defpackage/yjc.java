package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class yjc extends pa4 {
    public final byte X;
    public final Object Y;

    public yjc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final kwa B1(int i) {
        switch (this.X) {
            case 2:
                kwa kwaVar = (kwa) this.Y;
                kwaVar.b = 100.0f;
                kwaVar.a = 100.0f;
                return kwaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(yj2 yj2Var, eh9 eh9Var, View view, v4 v4Var) {
        pv2 pv2Var;
        switch (this.X) {
            case 2:
                super.S(yj2Var, eh9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    pv2Var = new pv2(collectionItemInfo);
                } else {
                    pv2Var = null;
                }
                if (pv2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) pv2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(yj2Var, eh9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(eh9 eh9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((akc) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(eh9Var);
            case 1:
                if (((akc) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(eh9Var);
            default:
                return super.V0(eh9Var);
        }
    }

    @Override
    public final void y0(eh9 eh9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(eh9Var, iArr);
                iArr[1] = Math.max(iArr[1], xsa.a(1) << 1);
                return;
            default:
                super.y0(eh9Var, iArr);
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

    public yjc(akc akcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = akcVar;
    }
}
