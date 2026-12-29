package acptTests;

import acptTests.auxiliary.DBData;
import bridgeProject.BridgeProject;
import bridgeProject.BridgeProxy;
import bridgeProject.RealBridge;

import java.util.HashMap;

public abstract class Driver {

	public static BridgeProject getBridge() {

		HashMap<String, String> studentIds = new HashMap<>();

		for (int i = 0; i < Math.min(DBData.students.length,
				DBData.studentIDs.length); i++) {

			studentIds.put(DBData.students[i][0],
					DBData.studentIDs[i]);
		}

		BridgeProxy bridge = new BridgeProxy();

		bridge.setRealBridge(new RealBridge(studentIds, true));

		return bridge;
	}
}