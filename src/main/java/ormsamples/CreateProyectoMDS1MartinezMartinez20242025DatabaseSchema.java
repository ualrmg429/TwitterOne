/**
 * Licensee: raulm(University of Almeria)
 * License Type: Academic
 */
package ormsamples;

import org.orm.*;
public class CreateProyectoMDS1MartinezMartinez20242025DatabaseSchema {
	public static void main(String[] args) {
		try {
			ORMDatabaseInitiator.createSchema(basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance());
			basededatos.ProyectoMDS1MartinezMartinez20242025PersistentManager.instance().disposePersistentManager();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
