package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
public final class whd implements View.OnClickListener {
    public final byte a;
    public final cid b;

    public whd(cid cidVar, byte b) {
        this.a = b;
        this.b = cidVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cid cidVar = this.b;
        switch (b) {
            case 0:
                if (cidVar.y != null) {
                    cn.x1(cidVar.R);
                    cidVar.t0(cidVar.y, null);
                    return;
                }
                return;
            case 1:
                if (cidVar.y != null) {
                    cn.x1(cidVar.R);
                    cidVar.t0(cidVar.y, null);
                    return;
                }
                return;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) cidVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(cidVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            cidVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = cidVar.R;
                            n7Var.setSelection(n7Var.length());
                            return;
                        }
                        cidVar.W = false;
                        cidVar.x0(true);
                        return;
                    }
                    cidVar.W = false;
                    cidVar.x0(true);
                    return;
                }
                cidVar.W = false;
                cidVar.x0(true);
                return;
            default:
                cidVar.p0();
                return;
        }
    }
}
