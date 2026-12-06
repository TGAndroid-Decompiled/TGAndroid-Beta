package defpackage;

import android.os.Bundle;
import org.json.JSONObject;
public final class wv0 extends xl3 {
    public final boolean[] J4;
    public final sw0 K4;
    public final uw0 L4;

    public wv0(uw0 uw0Var, Bundle bundle, boolean[] zArr, sw0 sw0Var) {
        super(bundle);
        this.L4 = uw0Var;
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
