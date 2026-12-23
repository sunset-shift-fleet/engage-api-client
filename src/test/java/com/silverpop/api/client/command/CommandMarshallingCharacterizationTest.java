package com.silverpop.api.client.command;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.silverpop.api.client.ApiCommand;
import com.silverpop.api.client.mailing.command.ScheduleMailingCommand;
import com.silverpop.api.client.xmlapi.XmlApiRequest;

/**
 * Characterizes result type and marshalled root element of default-constructed commands.
 */
public class CommandMarshallingCharacterizationTest {

	@DataProvider(name = "commands")
	public Object[][] commands() {
		return new Object[][] {
			{ new RawRecipientDataExportCommand(), "RawRecipientDataExport", "RawRecipientDataExportResult" },
			{ new TrackingMetricExportCommand(), "TrackingMetricExport", "TrackingMetricExportResult" },
			{ new WebTrackingDataExportCommand(), "WebTrackingDataExport", "WebTrackingDataExportResult" },
			{ new GetSentMailingsForListCommand(), "GetSentMailingsForList", "GetSentMailingsForListResult" },
			{ new GetAggregateTrackingForOrgCommand(), "GetAggregateTrackingForOrg", "GetAggregateTrackingResult" },
			{ new GetAggregateTrackingForUserCommand(), "GetAggregateTrackingForUser", "GetAggregateTrackingResult" },
			{ new GetAggregateTrackingForMailingCommand(), "GetAggregateTrackingForMailing", "GetAggregateTrackingResult" },
			{ new GetSentMailingsForUserCommand(), "GetSentMailingsForUser", "GetSentMailingsForUserResult" },
			{ new GetSentMailingsForOrgCommand(), "GetSentMailingsForOrg", "GetSentMailingsForOrgResult" },
			{ new GetProgramsByContactCommand(), "GetProgramsByContact", "GetProgramsByContactResult" },
			{ new GetProgramsCommand(), "GetPrograms", "GetProgramsResult" },
			{ new ExportListCommand(), "ExportList", "ExportListResult" },
			{ new JoinTableCommand(), "JoinTable", "JoinTableResult" },
			{ new UpdateRecipientCommand(), "UpdateRecipient", "RecipientResult" },
			{ new AddRecipientCommand(), "AddRecipient", "RecipientResult" },
			{ new ExportTableCommand(), "ExportTable", "ExportTableResult" },
			{ new CreateQueryCommand(), "CreateQuery", "CreateQueryResult" },
			{ new OptOutRecipientCommand(), "OptOutRecipient", "OptOutRecipientResult" },
			{ new AddListColumnCommand(), "AddListColumn", "AddListColumnResult" },
			{ new DeleteListCommand(), "DeleteList", "DeleteListResult" },
			{ new ForwardToFriendCommand(), "ForwardToFriend", "ForwardToFriendResult" },
			{ new SelectRecipientDataCommand(), "SelectRecipientData", "SelectRecipientDataResult" },
			{ new DoubleOptInRecipientCommand(), "DoubleOptInRecipient", "RecipientResult" },
			{ new AddDCRulesetCommand(), "AddDCRuleset", "AddDCRulesetResult" },
			{ new PurgeTableCommand(), "PurgeTable", "PurgeTableResult" },
			{ new SetColumnValueCommand(), "SetColumnValue", "DataJobResult" },
			{ new ScheduleMailingCommand(), "ScheduleMailing", null },
		};
	}

	@Test(dataProvider = "commands")
	public void resultTypeAndRootElement(ApiCommand command, String root, String resultName) {
		if (resultName != null) {
			assertEquals(command.getResultType().getSimpleName(), resultName);
		}
		String xml = new XmlApiRequest(command).marshallCommand();
		assertTrue(xml.startsWith("<Envelope>"), xml);
		assertTrue(xml.contains("<" + root), xml);
		assertTrue(xml.endsWith("</Envelope>"), xml);
	}
}
