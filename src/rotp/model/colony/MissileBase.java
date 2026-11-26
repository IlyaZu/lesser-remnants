/*
 * Copyright 2015-2020 Ray Fowler
 * Modifications Copyright 2025-2026 Ilya Zushinskiy
 * 
 * Licensed under the GNU General Public License, Version 3 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *     https://www.gnu.org/licenses/gpl-3.0.html
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package rotp.model.colony;

import java.io.Serializable;
import rotp.model.empires.Empire;
import rotp.model.ships.ShipWeaponMissileType;
import rotp.model.tech.Tech;
import rotp.model.tech.TechArmor;
import rotp.model.tech.TechBattleComputer;
import rotp.model.tech.TechDeflectorShield;
import rotp.model.tech.TechECMJammer;
import rotp.model.tech.TechLibrary;
import rotp.model.tech.TechMissileShield;
import rotp.model.tech.TechMissileWeapon;

public class MissileBase implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final float MINIMUM_COST = 120;
    private static final float BASE_HP = 80;

    private String armorId;
    private String missileId;
    private String scatterPackId;
    private String shieldId;
    private String computerId;
    private String ecmId;
    private String missileShieldId;

    private TechArmor armor()                      { return (TechArmor) tech(armorId); }
    public void armor(TechArmor m)                 { armorId = m != null ? m.id() : null; }
    public TechMissileWeapon missile()             { return (TechMissileWeapon) tech(missileId); }
    public void missile(TechMissileWeapon m)       { missileId = m != null ? m.id() : null; }
    public TechMissileWeapon scatterPack()         { return (TechMissileWeapon) tech(scatterPackId); }
    public void scatterPack(TechMissileWeapon m)   { scatterPackId = m != null ? m.id() : null; }
    private TechDeflectorShield shield()           { return (TechDeflectorShield) tech(shieldId); }
    public void shield(TechDeflectorShield m)      { shieldId = m != null ? m.id() : null; }
    private TechBattleComputer computer()          { return (TechBattleComputer) tech(computerId); }
    public void computer(TechBattleComputer m)     { computerId = m != null ? m.id() : null; }
    private TechECMJammer ecm()                    { return (TechECMJammer) tech(ecmId); }
    public void ecm(TechECMJammer m)               { ecmId = m != null ? m.id() : null; }
    private TechMissileShield missileShield()      { return (TechMissileShield) tech(missileShieldId); }
    public void missileShield(TechMissileShield m) { missileShieldId = m != null ? m.id() : null; }

    private Tech tech(String id) {
        // Tech are not serialised (and probably shouldn't be)
        // so they have to be re-fetched for use using ids.
        return TechLibrary.current().tech(id);
    }
    
    public float maxHits()        { return BASE_HP * armor().hitsAdj; }
    public int computerLevel()    { return computer().mark + 1; }  // attack level is computer + 1 for scanner
    public int beamDefense()      { return -2; }
    private int ecmLevel()        { return ecm() == null ? 0 : ecm().ecm(); }
    public int missileDefense()   { return beamDefense() + ecmLevel(); }
    public int bombDefense()      { return beamDefense() + ecmLevel(); }
    public float missileInterceptPct(ShipWeaponMissileType missile) {
        if (missileShieldId == null) {
            return 0;
        }
        
        float pct = missileShield().baseBlockPct - (missileShield().baseBlockAdjPerLevel * missile.tech().level);
        return Math.max(0, pct);
    }
    public float cost(Empire emp) {
        float cost = MINIMUM_COST;
        if (armorId != null)
            cost += cost(emp, armor(), armor().baseArmorCost);
        if (shieldId != null)
            cost += cost(emp, shield(), shield().baseShieldCost);
        if (missileId != null)
            cost += cost(emp, missile(), missile().baseMissileCost);
        if (scatterPackId != null)
            cost += cost(emp, scatterPack(), scatterPack().baseMissileCost);
        if (missileShieldId != null)
            cost += cost(emp, missileShield(), missileShield().baseMissileShieldCost);
        if (computerId != null)
            cost += cost(emp, computer(), computer().baseComputerCost);
        if (ecmId != null)
            cost += cost(emp, ecm(), ecm().baseECMCost);
        return cost;
    }
    
    private float cost(Empire empire, Tech tech, int baseCost) {
        return tech.costMiniaturization(empire) * baseCost;
    }
}
