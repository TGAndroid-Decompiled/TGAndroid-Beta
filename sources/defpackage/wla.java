package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wla extends r94 {
    public final gsa X;
    public final vla Y;
    public final uoa Z;

    public wla(uoa uoaVar, vla vlaVar) {
        super(100, false);
        this.Z = uoaVar;
        this.Y = vlaVar;
        this.X = new Object();
    }

    @Override
    public final gsa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        sc9 adapter = this.Y.h.getAdapter();
        uoa uoaVar = this.Z;
        joa[] joaVarArr = uoaVar.w1;
        if (adapter == uoaVar.R && !joaVarArr[5].a.isEmpty()) {
            document = ((t87) joaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        gsa gsaVar = this.X;
        gsaVar.b = 100.0f;
        gsaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                gsaVar.a = i2;
                gsaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    gsaVar.a = documentAttribute.w;
                    gsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return gsaVar;
    }

    @Override
    public final void S(dj2 dj2Var, md9 md9Var, View view, v4 v4Var) {
        uu2 uu2Var;
        super.S(dj2Var, md9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            uu2Var = new uu2(collectionItemInfo);
        } else {
            uu2Var = null;
        }
        if (uu2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(md9 md9Var, int[] iArr) {
        super.y0(md9Var, iArr);
        vla vlaVar = this.Y;
        int i = vlaVar.F;
        if (i != 0 && !uoa.j0(i)) {
            if (vlaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], ol.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], zoa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
