package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class vuc extends df4 {
    public final byte X;
    public final Object Y;

    public vuc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final c6b B1(int i) {
        switch (this.X) {
            case 2:
                c6b c6bVar = (c6b) this.Y;
                c6bVar.b = 100.0f;
                c6bVar.a = 100.0f;
                return c6bVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(em2 em2Var, sp9 sp9Var, View view, v4 v4Var) {
        qb5 qb5Var;
        switch (this.X) {
            case 2:
                super.S(em2Var, sp9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    qb5Var = new qb5(collectionItemInfo);
                } else {
                    qb5Var = null;
                }
                if (qb5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) qb5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(em2Var, sp9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(sp9 sp9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((yuc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(sp9Var);
            case 1:
                if (((yuc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(sp9Var);
            default:
                return super.V0(sp9Var);
        }
    }

    @Override
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(sp9Var, iArr);
                iArr[1] = Math.max(iArr[1], e2b.a(1) << 1);
                return;
            default:
                super.y0(sp9Var, iArr);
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

    public vuc(yuc yucVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = yucVar;
    }
}
