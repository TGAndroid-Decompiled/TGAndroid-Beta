package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class wq9 {
    public final RenderNode a;
    public final l61 b;
    public final txb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public wq9(RenderNode renderNode, l61 l61Var) {
        this.a = renderNode;
        this.b = l61Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        jb5 F;
        jb5 F2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        txb txbVar = this.c;
        txbVar.a = 0L;
        int i = 0;
        txbVar.b = false;
        l61 l61Var = this.b;
        boolean z2 = l61Var.b;
        pw6 pw6Var = (pw6) l61Var.c;
        int themedColor = pw6Var.getThemedColor(d7c.X5);
        RectF rectF = pw6Var.c0;
        txbVar.a(themedColor);
        txbVar.b(xwa.f());
        SparseArray sparseArray = pw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((z3d) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && r4d.c(view, pw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < pw6Var.fragmentView.getMeasuredWidth()) {
                ow6 ow6Var = (ow6) eVar;
                if (z2) {
                    F2 = ow6Var.k();
                } else {
                    F2 = ow6Var.F();
                }
                if (F2 != null) {
                    txbVar.c(rectF.left);
                    txbVar.c(rectF.top);
                    txbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (txbVar.b) {
            j = -1;
        } else {
            j = txbVar.a;
        }
        if (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) {
            z = false;
        } else {
            z = true;
        }
        this.e = width;
        this.f = height;
        this.d = j;
        if (z) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = pw6Var.fragmentView;
            SparseArray sparseArray2 = pw6Var.a;
            RectF rectF2 = pw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = pw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(pw6Var.getThemedColor(d7c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((z3d) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && r4d.c(view3, pw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < pw6Var.fragmentView.getMeasuredWidth()) {
                    ow6 ow6Var2 = (ow6) eVar2;
                    if (z2) {
                        F = ow6Var2.k();
                    } else {
                        F = ow6Var2.F();
                    }
                    jb5 jb5Var = F;
                    if (jb5Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        jb5Var.h(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
                        recordingCanvas.restore();
                        i++;
                        beginRecording = recordingCanvas;
                    }
                }
                recordingCanvas = beginRecording;
                i++;
                beginRecording = recordingCanvas;
            }
            this.a.endRecording();
        }
    }
}
