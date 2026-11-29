package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class yc9 {
    public final RenderNode a;
    public final n41 b;
    public final rhb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public yc9(RenderNode renderNode, n41 n41Var) {
        this.a = renderNode;
        this.b = n41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        k15 z2;
        k15 z3;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        rhb rhbVar = this.c;
        rhbVar.a = 0L;
        int i = 0;
        rhbVar.b = false;
        n41 n41Var = this.b;
        boolean z4 = n41Var.b;
        fl6 fl6Var = (fl6) n41Var.c;
        int themedColor = fl6Var.getThemedColor(brb.d6);
        RectF rectF = fl6Var.X;
        rhbVar.a(themedColor);
        rhbVar.b(rha.f());
        SparseArray sparseArray = fl6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((ilc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && amc.c(view, fl6Var.b, rectF) && rectF.right > 0.0f && rectF.left < fl6Var.fragmentView.getMeasuredWidth()) {
                el6 el6Var = (el6) eVar;
                if (z4) {
                    z3 = el6Var.j();
                } else {
                    z3 = el6Var.z();
                }
                if (z3 != null) {
                    rhbVar.c(rectF.left);
                    rhbVar.c(rectF.top);
                    rhbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (rhbVar.b) {
            j = -1;
        } else {
            j = rhbVar.a;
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
            View view2 = fl6Var.fragmentView;
            SparseArray sparseArray2 = fl6Var.a;
            RectF rectF2 = fl6Var.X;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = fl6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(fl6Var.getThemedColor(brb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((ilc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && amc.c(view3, fl6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < fl6Var.fragmentView.getMeasuredWidth()) {
                    el6 el6Var2 = (el6) eVar2;
                    if (z4) {
                        z2 = el6Var2.j();
                    } else {
                        z2 = el6Var2.z();
                    }
                    k15 k15Var = z2;
                    if (k15Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k15Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
