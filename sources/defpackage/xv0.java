package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class xv0 extends om3 {
    public final boolean[] J4;
    public final sw0 K4;
    public final vw0 L4;

    public xv0(vw0 vw0Var, Bundle bundle, boolean[] zArr, sw0 sw0Var) {
        super(bundle);
        this.L4 = vw0Var;
        this.J4 = zArr;
        this.K4 = sw0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        JSONObject jSONObject;
        super.onFragmentDestroy();
        boolean[] zArr = this.J4;
        if (!zArr[0]) {
            zArr[0] = true;
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
                jSONObject = null;
            }
            this.L4.u(this.K4, "requested_chat_failed", jSONObject);
        }
    }
}
