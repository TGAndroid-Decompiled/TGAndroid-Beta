package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
public final class yp implements eq, DialogInterface.OnClickListener {
    public jd a;
    public zp b;
    public CharSequence c;
    public final fq d;

    public yp(fq fqVar) {
        this.d = fqVar;
    }

    @Override
    public final boolean a() {
        jd jdVar = this.a;
        if (jdVar != null) {
            return jdVar.isShowing();
        }
        return false;
    }

    @Override
    public final int b() {
        return 0;
    }

    @Override
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void dismiss() {
        jd jdVar = this.a;
        if (jdVar != null) {
            jdVar.dismiss();
            this.a = null;
        }
    }

    @Override
    public final CharSequence e() {
        return this.c;
    }

    @Override
    public final Drawable f() {
        return null;
    }

    @Override
    public final void h(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override
    public final void l(int i, int i2) {
        if (this.b == null) {
            return;
        }
        fq fqVar = this.d;
        ed edVar = new ed(fqVar.getPopupContext(), (byte) 0);
        qc qcVar = (qc) edVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            qcVar.d = charSequence;
        }
        zp zpVar = this.b;
        int selectedItemPosition = fqVar.getSelectedItemPosition();
        qcVar.i = zpVar;
        qcVar.j = this;
        qcVar.m = selectedItemPosition;
        qcVar.l = true;
        jd a0 = edVar.a0();
        this.a = a0;
        AlertController$RecycleListView alertController$RecycleListView = a0.f.e;
        wp.d(alertController$RecycleListView, i);
        wp.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override
    public final int m() {
        return 0;
    }

    @Override
    public final void n(ListAdapter listAdapter) {
        this.b = (zp) listAdapter;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        fq fqVar = this.d;
        fqVar.setSelection(i);
        if (fqVar.getOnItemClickListener() != null) {
            fqVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
