package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zya extends we4 {
    public final v5b X;
    public final yya Y;
    public final s1b Z;

    public zya(s1b s1bVar, yya yyaVar) {
        super(100, false);
        this.Z = s1bVar;
        this.Y = yyaVar;
        this.X = new Object();
    }

    @Override
    public final v5b B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        to9 adapter = this.Y.h.getAdapter();
        s1b s1bVar = this.Z;
        h1b[] h1bVarArr = s1bVar.i1;
        if (adapter == s1bVar.H && !h1bVarArr[5].a.isEmpty()) {
            document = ((vh7) h1bVarArr[5].a.get(i)).I0();
        } else {
            document = null;
        }
        v5b v5bVar = this.X;
        v5bVar.b = 100.0f;
        v5bVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                v5bVar.a = i2;
                v5bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    v5bVar.a = documentAttribute.w;
                    v5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return v5bVar;
    }

    @Override
    public final void S(vl2 vl2Var, mp9 mp9Var, View view, v4 v4Var) {
        kb5 kb5Var;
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
            }
        }
    }

    @Override
    public final void y0(mp9 mp9Var, int[] iArr) {
        super.y0(mp9Var, iArr);
        yya yyaVar = this.Y;
        int i = yyaVar.y;
        if (i != 0 && !s1b.m0(i)) {
            if (yyaVar.y == 1) {
                iArr[1] = Math.max(iArr[1], an.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], w1b.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
